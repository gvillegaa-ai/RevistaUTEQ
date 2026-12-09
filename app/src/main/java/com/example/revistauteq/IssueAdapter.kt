package com.example.revistauteq

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.revistauteq.models.Issue

class IssueAdapter(private val datos: List<Issue>) :
    RecyclerView.Adapter<IssueAdapter.Holder>() {

    class Holder(p: View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val meta: TextView = p.findViewById(R.id.meta)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val portada: ImageView = p.findViewById(R.id.portada)
        val btnVerArticulos: View? = p.findViewById(R.id.btnVerArticulos)
        val btnChevron: View? = p.findViewById(R.id.btnChevron)
    }

    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_issue, p, false)
    )

    override fun getItemCount() = datos.size

    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.titulo
        h.meta.text = "EDICIÓN • VOL. ${x.volumen} NÚM. ${x.numero} (${x.anio})"
        h.fecha.text = "Publicado: ${x.fecha}"
        h.doi.text = if (x.doi.isNotBlank()) "DOI: ${x.doi}" else ""

        Glide.with(h.portada)
            .load(x.portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(h.portada)

        val abrirArticulos = View.OnClickListener {
            val i = Intent(it.context, PubsActivity::class.java)
            i.putExtra("issue_id", x.id)
            i.putExtra("titulo", x.titulo)
            it.context.startActivity(i)
        }

        h.itemView.setOnClickListener(abrirArticulos)
        h.btnVerArticulos?.setOnClickListener(abrirArticulos)
        h.btnChevron?.setOnClickListener(abrirArticulos)
    }
}