package com.example.inscripcion.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.inscripcion.Contratos.ContratoInscripcion
import com.example.inscripcion.Presentador.PresentadorInscripcion
import com.example.inscripcion.R

class MainActivity : AppCompatActivity(), ContratoInscripcion.Vista {
    private lateinit var presentador: ContratoInscripcion.Presentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txtMatricula: EditText = findViewById(R.id.edtMatricula)
        val txtNombre: EditText = findViewById(R.id.edtNombre)
        val txtPromedio: EditText = findViewById(R.id.edtPromedio)
        val txtCosto: EditText = findViewById(R.id.edtCosto)
        val spinner: Spinner = findViewById(R.id.spnCarrera)
        val btnConsultar: Button = findViewById(R.id.btnInscribir)

        presentador = PresentadorInscripcion(this)

        val opciones = arrayOf("Redes", "Aplicaciones web", "Estructura de datos", "Aplicaciones Moviles")
        val adaptador = ArrayAdapter(this,
            androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
            opciones)
        adaptador.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        spinner.adapter = adaptador

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnConsultar.setOnClickListener {
            val promedio = txtPromedio.text.toString().toFloatOrNull() ?: 0f
            val pago = txtCosto.text.toString().toFloatOrNull() ?: 0f
            presentador.Descuento(promedio, pago)
        }
    }

    override fun showDescuento(descuento: Float) {
        val matricula = findViewById<EditText>(R.id.edtMatricula).text.toString()
        val nombre = findViewById<EditText>(R.id.edtNombre).text.toString()
        val carrera = findViewById<Spinner>(R.id.spnCarrera).selectedItem.toString()
        val promedio = findViewById<EditText>(R.id.edtPromedio).text.toString().toFloatOrNull() ?: 0f

        val intent = Intent(this, VistaMostrarResultados::class.java)
        intent.putExtra("matricula", matricula)
        intent.putExtra("nombre", nombre)
        intent.putExtra("carrera", carrera)
        intent.putExtra("promedio", promedio)
        intent.putExtra("pagoFinal", descuento)
        startActivity(intent)
    }

    override fun showError(msg: String) {

    }
}
