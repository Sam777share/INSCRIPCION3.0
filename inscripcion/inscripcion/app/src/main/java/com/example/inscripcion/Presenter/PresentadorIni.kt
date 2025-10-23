package com.example.inscripcion.Presenter

import com.example.inscripcion.Contract.ContratoIni
import com.example.inscripcion.Model.ModeloIni

class PresentadorIni(private val vista: ContratoIni.VistaIni) : ContratoIni.PresentadorIni {

    private val modelo = ModeloIni()

    override fun procesarDatos(matricula: String, nombre: String, carrera: String, promedio: String) {
        if (matricula.isEmpty() || nombre.isEmpty() || carrera.isEmpty() || promedio.isEmpty()) {
            vista.mostrarError("Por favor, llena todos los campos")
            return
        }

        try {
            val promedioFloat = promedio.toFloat()
            val montoFinal = modelo.calcularMonto(promedioFloat)
            vista.navegarBeca(matricula, nombre, carrera, promedioFloat, montoFinal)
        } catch (e: NumberFormatException) {
            vista.mostrarError("El promedio debe ser numérico")
        }
    }
}