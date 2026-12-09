package com.example.revistauteq

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.revistauteq.api.Api
import com.example.revistauteq.models.Issue

class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("journal_id").orEmpty()
        val tituloJournal = intent.getStringExtra("titulo").orEmpty()
        if (id.isBlank()) { finish(); return }

        val tituloPantalla = if (tituloJournal.isNotBlank()) tituloJournal else "Ediciones de la revista"
        configurarLista(tituloPantalla, 1, adaptador) { cargar() }
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado?.text = "Cargando ediciones..."
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length()) {
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            }
            adaptador.notifyDataSetChanged()
            estado?.text = if (datos.isEmpty()) "Sin ediciones · Tocar para actualizar"
            else "${datos.size} ediciones disponibles · Tocar para actualizar 🔄"
        }, {
            estado?.text = "$it · Tocar para reintentar"
        })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}