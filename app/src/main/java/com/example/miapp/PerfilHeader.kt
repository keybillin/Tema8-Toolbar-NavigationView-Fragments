package com.example.miapp

import android.content.Context
import android.graphics.BitmapFactory
import android.net.Uri
import android.text.InputType
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.io.File

/**
 * Añadido a la práctica: permite cambiar la foto y el nombre de la cabecera del menú.
 * - Tocar la foto abre el selector de fotos del sistema (no pide permisos).
 * - Tocar el nombre abre un cuadro para escribirlo.
 * La foto se copia a la memoria interna y el nombre se guarda en SharedPreferences,
 * así se conservan al cerrar la app. Si no se ha cambiado nada se usan
 * @drawable/me y el texto de nav_header.xml.
 */
class PerfilHeader(private val activity: AppCompatActivity, header: View) {

    private val foto: ImageView = header.findViewById(R.id.profile_image)
    private val nombre: TextView = header.findViewById(R.id.nombre_perfil)
    private val prefs = activity.getSharedPreferences("perfil", Context.MODE_PRIVATE)
    private val archivoFoto = File(activity.filesDir, "foto_perfil.jpg")

    // Debe registrarse durante onCreate de la Activity.
    private val elegirFoto = activity.registerForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? -> if (uri != null) guardarFoto(uri) }

    init {
        prefs.getString(CLAVE_NOMBRE, null)?.let { nombre.text = it }
        if (archivoFoto.exists()) mostrarFotoGuardada()

        foto.setOnClickListener {
            elegirFoto.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        }
        nombre.setOnClickListener { editarNombre() }
    }

    private fun guardarFoto(uri: Uri) {
        try {
            activity.contentResolver.openInputStream(uri)?.use { entrada ->
                archivoFoto.outputStream().use { salida -> entrada.copyTo(salida) }
            }
            mostrarFotoGuardada()
        } catch (e: Exception) {
            Toast.makeText(activity, "No se pudo cargar la foto", Toast.LENGTH_SHORT).show()
        }
    }

    private fun mostrarFotoGuardada() {
        // Se reduce la imagen para no cargar en memoria una foto de cámara completa.
        val opciones = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(archivoFoto.path, opciones)
        var escala = 1
        while (opciones.outWidth / escala > 512 || opciones.outHeight / escala > 512) escala *= 2
        val bitmap = BitmapFactory.decodeFile(
            archivoFoto.path, BitmapFactory.Options().apply { inSampleSize = escala }
        )
        if (bitmap != null) foto.setImageBitmap(bitmap)
    }

    private fun editarNombre() {
        val campo = EditText(activity).apply {
            setText(nombre.text)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_CAP_WORDS
            setSelection(text.length)
        }
        val margen = (20 * activity.resources.displayMetrics.density).toInt()
        val contenedor = FrameLayout(activity).apply {
            setPadding(margen, margen / 2, margen, 0)
            addView(campo)
        }
        MaterialAlertDialogBuilder(activity)
            .setTitle("Nombre del perfil")
            .setView(contenedor)
            .setPositiveButton("Guardar") { _, _ ->
                val texto = campo.text.toString().trim()
                if (texto.isNotEmpty()) {
                    nombre.text = texto
                    prefs.edit().putString(CLAVE_NOMBRE, texto).apply()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private companion object {
        const val CLAVE_NOMBRE = "nombre"
    }
}
