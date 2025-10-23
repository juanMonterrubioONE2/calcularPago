package com.example.calcularpago.Modelo

import com.example.calcularpago.Contrato.ContratoPago

class PagoModelo : ContratoPago.Modelo {

    override fun calcularMontoFinal(promedio: Double): Double {
        val montoBase = 1500.0

        return when {
            promedio >= 9.5 -> montoBase - 600
            promedio >= 8.5 -> montoBase - 300
            else -> montoBase
        }
    }
}