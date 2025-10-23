package com.example.calcularpago.presentador

import com.example.calcularpago.Contrato.ContratoPago
import com.example.calcularpago.Modelo.PagoModelo

class PagoPresentador(private val vista: ContratoPago.Vista) : ContratoPago.Presentador {

    private val modelo: ContratoPago.Modelo = PagoModelo()

    override fun calcularPago(matricula: String, nombre: String, promedio: String, carrera: String) {
        when {
            matricula.trim().isEmpty() -> vista.mostrarError("Ingrese la matrícula")
            nombre.trim().isEmpty() -> vista.mostrarError("Ingrese el nombre")
            promedio.trim().isEmpty() -> vista.mostrarError("Ingrese el promedio")
            carrera == "Seleccione carrera" -> vista.mostrarError("Seleccione una carrera")
            else -> {
                try {
                    val promedioNum = promedio.toDouble()
                    if (promedioNum < 0 || promedioNum > 10) {
                        vista.mostrarError("El promedio debe estar entre 0 y 10")
                    } else {
                        val montoFinal = modelo.calcularMontoFinal(promedioNum)
                        vista.navegarAResultados(nombre, carrera, promedio, montoFinal)
                    }
                } catch (e: NumberFormatException) {
                    vista.mostrarError("El promedio debe ser un número válido")
                }
            }
        }
    }
}