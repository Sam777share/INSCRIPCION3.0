package com.example.inscripcion.View

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import com.example.inscripcion.Presenter.PresentadorIni
import com.example.inscripcion.Contract.ContratoIni

class MainActivity : AppCompatActivity(), ContratoIni.VistaIni {

    private lateinit var presentador: PresentadorIni
    private lateinit var txtMatricula: EditText
    private lateinit var txtNombre: EditText
    private lateinit var txtPromedio: EditText
    private lateinit var spCarrera: Spinner
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vista_ini) // <- debe coincidir con el nombre del XML

        presentador = PresentadorIni(this)

        txtMatricula = findViewById(R.id.txtMatricula)
        txtNombre = findViewById(R.id.txtNombre)
        txtPromedio = findViewById(R.id.txtPromedio)
        spCarrera = findViewById(R.id.spCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        val carreras = arrayOf(
            "Ingeniería en TI",
            "Diseño Digital",
            "Administración",
            "Negocios",
            "Contabilidad"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spCarrera.adapter = adapter

        btnEnviar.setOnClickListener {
            presentador.procesarDatos(
                txtMatricula.text.toString(),
                txtNombre.text.toString(),
                spCarrera.selectedItem.toString(),
                txtPromedio.text.toString()
            )
        }
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun navegarBeca(
        matricula: String,
        nombre: String,
        carrera: String,
        promedio: Float,
        montoFinal: Float
    ) {
        val intent = Intent(this, Beca::class.java)
        intent.putExtra("matricula", matricula)
        intent.putExtra("nombre", nombre)
        intent.putExtra("carrera", carrera)
        intent.putExtra("promedio", promedio)
        intent.putExtra("monto", montoFinal)
        startActivity(intent)
    }
}