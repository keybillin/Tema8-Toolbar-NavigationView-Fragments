package com.example.miapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Diapositiva 17: referencias a las vistas y al NavController.
        val drawer = findViewById<DrawerLayout>(R.id.drawer_layout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val host = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = host.navController

        // Diapositiva 18: los siete destinos principales muestran ☰; Detalle muestra ←.
        val config = AppBarConfiguration(
            setOf(R.id.homeFragment,
                  R.id.clientesFragment,
                  R.id.productosFragment,
                  R.id.noticiasFragment,
                  R.id.revistasFragment,
                  R.id.videosFragment,
                  R.id.tiktokFragment),
            drawer
        )
        NavigationUI.setupWithNavController(toolbar, navController, config)
        NavigationUI.setupWithNavController(navView, navController)

        // Diapositiva 22: Atrás cierra primero el menú lateral.
        val closeDrawer = object : OnBackPressedCallback(false) {
            override fun handleOnBackPressed() {
                drawer.closeDrawer(GravityCompat.START)
            }
        }
        onBackPressedDispatcher.addCallback(this, closeDrawer)
        drawer.addDrawerListener(object : DrawerLayout.SimpleDrawerListener() {
            override fun onDrawerSlide(view: View, offset: Float) {
                closeDrawer.isEnabled = offset > 0f
            }
            override fun onDrawerClosed(view: View) {
                closeDrawer.isEnabled = false
            }
        })
        closeDrawer.isEnabled = drawer.isDrawerVisible(GravityCompat.START)

        // Diapositiva 24 (opcional): acción adicional en la Toolbar.
        toolbar.inflateMenu(R.menu.toolbar_menu)
        toolbar.setOnMenuItemClickListener { item ->
            if (item.itemId == R.id.action_info) {
                Toast.makeText(this, "Mi App", Toast.LENGTH_SHORT).show()
                true
            } else false
        }

        // Añadido (no está en el documento): foto y nombre de la cabecera editables.
        PerfilHeader(this, navView.getHeaderView(0))

        // Añadido: la cabecera del menú empieza debajo de la barra de estado, como en la
        // captura del documento (con edge-to-edge quedaba tapada por la hora y los iconos).
        val header = navView.getHeaderView(0)
        val altoCabecera = header.layoutParams.height

        // Diapositiva 26: evitar que las barras del sistema tapen el contenido.
        val content = findViewById<View>(R.id.main_content)
        ViewCompat.setOnApplyWindowInsetsListener(content) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                or WindowInsetsCompat.Type.displayCutout())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            header.setPadding(0, bars.top, 0, 0)
            header.layoutParams.height = altoCabecera + bars.top
            header.requestLayout()
            insets
        }

    }
}
