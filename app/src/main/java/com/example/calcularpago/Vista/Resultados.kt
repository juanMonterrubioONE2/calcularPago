package com.example.calcularpago.Vista

import android.os.Bundle
import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calcularpago.R

class Resultados : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultados)

        val txvNombre = findViewById<TextView>(R.id.txvNombre)
        val txvCarrera = findViewById<TextView>(R.id.txvCarrera)
        val txvPromedio = findViewById<TextView>(R.id.txvPromedio)
        val txvMontoPago = findViewById<TextView>(R.id.txvMontoPago)
        val txvMontoFinal = findViewById<TextView>(R.id.txvMontoFinal)

        val nombre = intent.getStringExtra("nombre") ?: "No especificado"
        val carrera = intent.getStringExtra("carrera") ?: "No especificada"
        val promedio = intent.getStringExtra("promedio") ?: "0.0"
        val montoFinal = intent.getDoubleExtra("montoFinal", 0.0)

        val montoBase = 1500.0
        val descuento = when {
            promedio.toDoubleOrNull() ?: 0.0 >= 9.5 -> 40
            promedio.toDoubleOrNull() ?: 0.0 >= 8.5 -> 20
            else -> 0
        }


        txvNombre.text = "Nombre: $nombre"
        txvCarrera.text = "Carrera: $carrera"
        txvPromedio.text = "Promedio: $promedio"
        txvMontoPago.text = "Monto a pagar $${String.format("%.2f", montoBase)}"
        txvMontoFinal.text = "Monto final: $${String.format("%.2f", montoFinal)}"+
                if (descuento > 0) " (Descuento: $descuento%)" else ""
    }
}