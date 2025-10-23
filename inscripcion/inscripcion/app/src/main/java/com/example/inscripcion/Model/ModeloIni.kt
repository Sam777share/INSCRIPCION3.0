package com.example.inscripcion.Model

import com.example.inscripcion.Contract.ContratoIni

class ModeloIni : ContratoIni.ModeloIni {

    override fun calcularMonto(promedio: Float): Float {
        val montoBase = 1000f
        return when {
            promedio >= 9 -> montoBase * 0.8f
            promedio >= 8 -> montoBase * 0.9f
            else -> montoBase
        }
    }
}