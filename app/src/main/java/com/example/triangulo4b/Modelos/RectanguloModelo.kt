package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoRectangulo

class RectanguloModelo : ContratoRectangulo.Modelo {

    /**
     * Calcula el área del rectángulo
     * Fórmula: área = base × altura
     */
    override fun area(base: Float, altura: Float): Float {
        return base * altura
    }

    /**
     * Calcula el perímetro del rectángulo
     * Fórmula: perímetro = 2 × (base + altura)
     */
    override fun perimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    /**
     * Determina si la figura es un cuadrado o un rectángulo
     * @return "Cuadrado" si base y altura son iguales, "Rectángulo" en caso contrario
     */
    override fun tipo(base: Float, altura: Float): String {
        return if (base == altura) {
            "Cuadrado"
        } else {
            "Rectángulo"
        }
    }

    /**
     * Valida que las dimensiones sean positivas
     */
    override fun valida(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0
    }
}