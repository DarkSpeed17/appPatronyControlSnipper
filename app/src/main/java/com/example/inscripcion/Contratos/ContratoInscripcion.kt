package com.example.inscripcion.Contratos

interface ContratoInscripcion {

    interface Modelo{
        fun Descuento(Promedio: Float,pago: Float): Float
        fun valida(Promedio: Float,pago: Float): Boolean
    }

    interface Vista{
        fun showDescuento(descuento: Float)
        fun showError(msg: String)
    }

    interface Presentador{
        fun Descuento(Promedio: Float,pago: Float)
    }
}