package com.example.revistauteq

import android.content.Intent
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

fun AppCompatActivity.configurarLista(
    titulo: String,
    pestanaActiva: Int, // 0 = Revistas, 1 = Ediciones, 2 = Articulos
    adaptador: RecyclerView.Adapter<*>,
    recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)

    val encabezado = findViewById<TextView>(R.id.encabezado)
    encabezado?.text = titulo

    findViewById<TextView>(R.id.estado)?.setOnClickListener { recargar() }

    findViewById<RecyclerView>(R.id.lista)?.apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }

    // Configurar pestañas inferiores
    val iconRevistas = findViewById<ImageView>(R.id.iconTabRevistas)
    val lblRevistas = findViewById<TextView>(R.id.lblTabRevistas)
    val iconEdiciones = findViewById<ImageView>(R.id.iconTabEdiciones)
    val lblEdiciones = findViewById<TextView>(R.id.lblTabEdiciones)
    val iconArticulos = findViewById<ImageView>(R.id.iconTabArticulos)
    val lblArticulos = findViewById<TextView>(R.id.lblTabArticulos)

    val verde = ContextCompat.getColor(this, R.color.primary_green)
    val gris = ContextCompat.getColor(this, android.R.color.darker_gray)

    when (pestanaActiva) {
        0 -> {
            iconRevistas?.setColorFilter(verde)
            lblRevistas?.setTextColor(verde)
            iconEdiciones?.setColorFilter(gris)
            lblEdiciones?.setTextColor(gris)
            iconArticulos?.setColorFilter(gris)
            lblArticulos?.setTextColor(gris)
        }
        1 -> {
            iconRevistas?.setColorFilter(gris)
            lblRevistas?.setTextColor(gris)
            iconEdiciones?.setColorFilter(verde)
            lblEdiciones?.setTextColor(verde)
            iconArticulos?.setColorFilter(gris)
            lblArticulos?.setTextColor(gris)
        }
        2 -> {
            iconRevistas?.setColorFilter(gris)
            lblRevistas?.setTextColor(gris)
            iconEdiciones?.setColorFilter(gris)
            lblEdiciones?.setTextColor(gris)
            iconArticulos?.setColorFilter(verde)
            lblArticulos?.setTextColor(verde)
        }
    }

    findViewById<android.view.View>(R.id.btnTabRevistas)?.setOnClickListener {
        if (pestanaActiva != 0) {
            val i = Intent(this, RevistasActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(i)
        }
    }

    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, 0, i.right, i.bottom)
        w
    }
}