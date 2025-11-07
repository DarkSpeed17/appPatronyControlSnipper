package com.example.inscripcion.Modelo

import com.example.inscripcion.Contratos.ContratoInscripcion

class ModeloInscripcion: ContratoInscripcion.Modelo {

    override fun Descuento(Promedio: Float, pago: Float): Float {
        var descuento = 0f
        if (Promedio >= 9.5f) {
            descuento = pago * 0.04f
        } else if (Promedio >= 8.5f) {
            descuento = pago * 0.02f
        }
        return pago - descuento
    }

    override fun valida(Promedio: Float, pago: Float): Boolean {
        return Promedio > 0 && pago > 0
    }
}
