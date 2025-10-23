package com.example.inscripcion.View

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R

class Beca : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_beca)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        val matricula = intent.getStringExtra("matricula")
        val nombre = intent.getStringExtra("nombre")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getFloatExtra("promedio", 0f)
        val monto = intent.getFloatExtra("monto", 0f)

        val texto = """
            Matrícula: $matricula
            Nombre: $nombre
            Carrera: $carrera
            Promedio: $promedio
            Monto a pagar: $$monto
        """.trimIndent()

        txtResultado.text = texto
    }
}