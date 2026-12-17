package com.example.miapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

// Diapositiva 20: el botón btn_detalle navega a Detalle mediante la acción del graph.
class ClientesFragment : Fragment(R.layout.fragment_clientes) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<Button>(R.id.btn_detalle)
            .setOnClickListener {
                findNavController().navigate(
                    R.id.action_clientes_to_detalle
                )
            }
    }
}
