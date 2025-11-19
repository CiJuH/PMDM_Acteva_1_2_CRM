package com.example.crm.actividades

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import com.example.crm.R
import com.example.crm.base_de_datos.BaseDeDatosClientes
import com.example.crm.modelos.Cliente
import android.widget.ScrollView


class ActividadFormularioCliente : AppCompatActivity() {

    private lateinit var baseDatos: BaseDeDatosClientes
    private var idClienteEditar: Int? = null

    // Elementos del layout
    private lateinit var campoNombre: EditText
    private lateinit var campoCorreo: EditText
    private lateinit var campoTelefono: EditText
    private lateinit var botonGuardarCliente: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.actividad_formulario_cliente)

        val layoutFormulario = findViewById<ScrollView>(R.id.layoutFormulario)

        // Ajuste automático de padding para notch / barra de navegación
        ViewCompat.setOnApplyWindowInsetsListener(layoutFormulario) { view, insets ->
            view.setPadding(
                view.paddingLeft,
                insets.systemWindowInsetTop,
                view.paddingRight,
                insets.systemWindowInsetBottom
            )
            insets.consumeSystemWindowInsets()
        }

        // Inicializamos los elementos del layout
        campoNombre = findViewById(R.id.campoNombre)
        campoCorreo = findViewById(R.id.campoCorreo)
        campoTelefono = findViewById(R.id.campoTelefono)
        botonGuardarCliente = findViewById(R.id.botonGuardarCliente)

        baseDatos = BaseDeDatosClientes(this)

        idClienteEditar = intent.getIntExtra("idCliente", -1)
            .takeIf { it != -1 }

        if (idClienteEditar != null) {
            cargarDatosCliente()
        }

        botonGuardarCliente.setOnClickListener {
            guardarCliente()
        }
    }

    private fun cargarDatosCliente() {
        val cliente = baseDatos.obtenerTodosLosClientes()
            .firstOrNull { it.idCliente == idClienteEditar } ?: return

        campoNombre.setText(cliente.nombreCompleto)
        campoCorreo.setText(cliente.correoElectronico)
        campoTelefono.setText(cliente.numeroTelefono)
    }

    private fun guardarCliente() {
        val regexTelefono = Regex("^[6789][0-9 ]{8,}$")
        val nombre = campoNombre.text.toString()
        val correo = campoCorreo.text.toString()
        val telefono = campoTelefono.text.toString()
        val telefonoNormalizado = telefono.replace(" ", "")

        fun String.toTitleCase(): String {
            return this.split(" ").joinToString(" ") { palabra ->
                palabra.lowercase().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
            }
        }

        if (nombre.isBlank() || correo.isBlank() || telefono.isBlank()) {
            Toast.makeText(this, "Faltan datos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        if (!correo.contains("@")) {
            Toast.makeText(this, "Formato de correo incorrecto", Toast.LENGTH_SHORT).show()
            return
        }

        if (telefono.length < 9) {
            Toast.makeText(this, "Teléfono demasiado corto", Toast.LENGTH_SHORT).show()
            return
        }
        if (telefonoNormalizado.length != 9 || !regexTelefono.matches(telefono)) {
            Toast.makeText(this, "Teléfono incorrecto", Toast.LENGTH_SHORT).show()
            return
        }

        val cliente = Cliente(
            idCliente = idClienteEditar ?: 0,
            nombreCompleto = nombre.toTitleCase(),
            correoElectronico = correo.lowercase(),
            numeroTelefono = telefonoNormalizado
        )

        if (idClienteEditar == null) {
            baseDatos.insertarCliente(cliente)
        } else {
            baseDatos.actualizarCliente(cliente)
        }

        finish()
    }
}
