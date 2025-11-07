package com.example.inscripcion.Vistas

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.R

class VistaMostrarResultados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_vista_mostrar_resultados)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val matricula = intent.getStringExtra("matricula") ?: ""
        val nombre = intent.getStringExtra("nombre") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getFloatExtra("promedio", 0f)
        val pagoFinal = intent.getFloatExtra("pagoFinal", 0f)

        val txtMatricula: TextView = findViewById(R.id.txtMatricula)
        val txtNombre: TextView = findViewById(R.id.txtNombre)
        val txtCarrera: TextView = findViewById(R.id.txtInscritoA)
        val txtPromedio: TextView = findViewById(R.id.txtPromedio)
        val txtPago: TextView = findViewById(R.id.txtPago)

        txtMatricula.text = "Matrícula: $matricula"
        txtNombre.text = "Nombre: $nombre"
        txtCarrera.text = "Inscrito a: $carrera"
        txtPromedio.text = "Promedio: $promedio"
        txtPago.text = "Pago: $pagoFinal"
    }
}
