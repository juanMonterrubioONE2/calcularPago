package com.example.calcularpago.Contrato

interface ContratoPago {

    interface Vista {
        fun navegarAResultados(nombre: String, carrera: String, promedio: String, montoFinal: Double)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularPago(matricula: String, nombre: String, promedio: String, carrera: String)
    }

    interface Modelo {
        fun calcularMontoFinal(promedio: Double): Double
    }
}