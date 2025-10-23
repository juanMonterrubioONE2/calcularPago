package com.example.calcularpago.Vista
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calcularpago.Contrato.ContratoPago

import com.example.calcularpago.R
import com.example.calcularpago.presentador.PagoPresentador

class MainActivity : AppCompatActivity(), ContratoPago.Vista {


    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var btnEnviar: Button

    private lateinit var presentador: ContratoPago.Presentador
    private var carreraSeleccionada = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMatricula = findViewById<EditText>(R.id.edtMatricula)
        edtNombre = findViewById<EditText>(R.id.edtNombre)
        edtPromedio = findViewById<EditText>(R.id.edtPromedio)
        spnCarrera = findViewById<Spinner>(R.id.spnCarrera)
        btnEnviar = findViewById<Button>(R.id.btnEnviar)
        presentador = PagoPresentador(this)

        elegirCarrera()

        btnEnviar.setOnClickListener {
            val matricula = edtMatricula.text.toString()
            val nombre = edtNombre.text.toString()
            val promedio = edtPromedio.text.toString()

            presentador.calcularPago(matricula, nombre, promedio, carreraSeleccionada)
        }
    }

    private fun elegirCarrera() {
        val carreras = arrayOf("Seleccione carrera", "Ingeniería en TI", "Diseño Digital", "Administración")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnCarrera.adapter = adapter

        spnCarrera.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View?, position: Int, id: Long) {
                carreraSeleccionada = if (position > 0) carreras[position] else "Seleccione carrera"
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                carreraSeleccionada = "Seleccione carrera"
            }
        }
    }

    override fun navegarAResultados(nombre: String, carrera: String, promedio: String, montoFinal: Double) {
        val intent = Intent(this, Resultados::class.java).apply {
            putExtra("nombre", nombre)
            putExtra("carrera", carrera)
            putExtra("promedio", promedio)
            putExtra("montoFinal", montoFinal)
        }
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}