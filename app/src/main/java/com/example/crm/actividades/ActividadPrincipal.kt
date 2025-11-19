package com.example.crm.actividades

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.crm.R
import com.example.crm.adaptadores.AdaptadorListaClientes
import com.example.crm.base_de_datos.BaseDeDatosClientes
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ActividadPrincipal : AppCompatActivity() {

    private lateinit var baseDatos: BaseDeDatosClientes
    private lateinit var recyclerClientes: RecyclerView
    private lateinit var botonAgregarCliente: FloatingActionButton
    private lateinit var textoSinClientes: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actividad_principal)

        val layoutPrincipal = findViewById<RelativeLayout>(R.id.layoutPrincipal)

        // Ajuste automático de padding para notch / barra de navegación
        ViewCompat.setOnApplyWindowInsetsListener(layoutPrincipal) { view, insets ->
            view.setPadding(
                view.paddingLeft,
                insets.systemWindowInsetTop,
                view.paddingRight,
                insets.systemWindowInsetBottom
            )
            insets.consumeSystemWindowInsets()
        }

        // Inicializamos los elementos del layout
        recyclerClientes = findViewById(R.id.recyclerClientes)
        botonAgregarCliente = findViewById(R.id.botonAgregarCliente)
        textoSinClientes = findViewById(R.id.textoSinClientes)

        baseDatos = BaseDeDatosClientes(this)

        botonAgregarCliente.setOnClickListener {
            startActivity(Intent(this, ActividadFormularioCliente::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        cargarListaClientes()
    }

    private fun cargarListaClientes() {
        val listaClientes = baseDatos.obtenerTodosLosClientes()

        // Mostrar/ocultar mensaje si la lista está vacía
        textoSinClientes.visibility = if (listaClientes.isEmpty()) {
            View.VISIBLE
        } else {
            View.GONE
        }

        recyclerClientes.layoutManager = LinearLayoutManager(this)
        recyclerClientes.adapter = AdaptadorListaClientes(
            listaClientes,
            alHacerClickEnCliente = { cliente ->
                val intent = Intent(this, ActividadFormularioCliente::class.java)
                intent.putExtra("idCliente", cliente.idCliente)
                startActivity(intent)
            },
            alHacerClickLargoEnCliente = { cliente ->
                androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Eliminar cliente")
                    .setMessage("¿Seguro que quieres eliminar a ${cliente.nombreCompleto}?")
                    .setPositiveButton("Sí") { _, _ ->
                        baseDatos.eliminarCliente(cliente.idCliente)
                        cargarListaClientes()
                    }
                    .setNegativeButton("No", null)
                    .show()
            }
        )
    }
}
