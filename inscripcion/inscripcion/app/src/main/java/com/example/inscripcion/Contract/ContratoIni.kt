package com.example.inscripcion.Contract

interface ContratoIni {

    interface ModeloIni {
        fun calcularMonto(promedio: Float): Float
    }

    interface PresentadorIni {
        fun procesarDatos(matricula: String, nombre: String, carrera: String, promedio: String)
    }

    interface VistaIni {
        fun mostrarError(mensaje: String)
        fun navegarBeca(matricula: String, nombre: String, carrera: String, promedio: Float, montoFinal: Float)
    }
}