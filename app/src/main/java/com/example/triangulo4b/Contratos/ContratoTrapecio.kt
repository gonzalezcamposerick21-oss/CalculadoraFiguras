package com.example.triangulo4b.Contratos

interface ContratoTrapecio {
    interface Modelo {
        fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float
        fun tipo(lado1: Float, lado2: Float): String
        fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean
    }

    interface Vista {
        fun showArea(area: Float)
        fun showPerimetro(perimetro: Float)
        fun showTipo(tipo: String)
        fun showError(msg: String)
    }

    interface Presentador {
        fun area(baseMayor: Float, baseMenor: Float, altura: Float)
        fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float)
        fun tipo(lado1: Float, lado2: Float)
    }
}