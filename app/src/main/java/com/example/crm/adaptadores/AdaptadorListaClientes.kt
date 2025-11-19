package com.example.crm.adaptadores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.crm.R
import com.example.crm.modelos.Cliente

class AdaptadorListaClientes(
    private var listaClientes: MutableList<Cliente>,
    private val alHacerClickEnCliente: (Cliente) -> Unit,
    private val alHacerClickLargoEnCliente: (Cliente) -> Unit
) : RecyclerView.Adapter<AdaptadorListaClientes.ClienteViewHolder>() {

    inner class ClienteViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val textoNombre: TextView = vista.findViewById(R.id.textoNombreItem)
        val textoCorreo: TextView = vista.findViewById(R.id.textoCorreoItem)
        val textoTelefono: TextView = vista.findViewById(R.id.textoTelefonoItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClienteViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cliente, parent, false)
        return ClienteViewHolder(vista)
    }

    override fun getItemCount(): Int = listaClientes.size

    override fun onBindViewHolder(holder: ClienteViewHolder, position: Int) {
        val cliente = listaClientes[position]

        holder.textoNombre.text = cliente.nombreCompleto
        holder.textoCorreo.text = cliente.correoElectronico
        holder.textoTelefono.text = cliente.numeroTelefono

        // click normal
        holder.itemView.setOnClickListener {
            alHacerClickEnCliente(cliente)
        }

        // click largo
        holder.itemView.setOnLongClickListener {
            alHacerClickLargoEnCliente(cliente)
            true
        }
    }
}
