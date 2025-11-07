package com.example.inscripcion.Presentador

import com.example.inscripcion.Contratos.ContratoInscripcion
import com.example.inscripcion.Modelo.ModeloInscripcion

class PresentadorInscripcion(private val vista: ContratoInscripcion.Vista) : ContratoInscripcion.Presentador {
    private val modelo: ContratoInscripcion.Modelo = ModeloInscripcion()

    override fun Descuento(Promedio: Float, pago: Float) {
        if (modelo.valida(Promedio, pago)) {
            val pagoFinal = modelo.Descuento(Promedio, pago)
            vista.showDescuento(pagoFinal)
        } else {
            vista.showError("Datos incorrectos")
        }
    }
}
