package com.example.actividadfisicaapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ActivityAdapter(private var listaSesiones: MutableList<ActivitySession>) :
    RecyclerView.Adapter<ActivityAdapter.SesionViewHolder>() {

    class SesionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNombre: TextView = view.findViewById(R.id.tvItemNombre)
        val tvDuracion: TextView = view.findViewById(R.id.tvItemDuracion)
        val tvFecha: TextView = view.findViewById(R.id.tvItemFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SesionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sesion, parent, false)
        return SesionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SesionViewHolder, position: Int) {
        val sesion = listaSesiones[position]
        holder.tvNombre.text = sesion.nombre
        holder.tvDuracion.text = "${sesion.duracion} min"
        holder.tvFecha.text = sesion.fecha
    }

    override fun getItemCount() = listaSesiones.size
}