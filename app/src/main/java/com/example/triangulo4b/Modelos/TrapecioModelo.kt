package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoTrapecio

class TrapecioModelo : ContratoTrapecio.Modelo {

    /**
     * Calcula el área del trapecio
     * Fórmula: área = ((base mayor + base menor) × altura) / 2
     */
    override fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float {
        return ((baseMayor + baseMenor) * altura) / 2
    }

    /**
     * Calcula el perímetro del trapecio
     * Fórmula: perímetro = base mayor + base menor + lado1 + lado2
     */
    override fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float {
        return baseMayor + baseMenor + lado1 + lado2
    }

    /**
     * Determina si el trapecio es isósceles (lados no paralelos iguales) o escaleno
     * @return "Trapecio Isósceles" si los lados son iguales, "Trapecio Escaleno" en caso contrario
     */
    override fun tipo(lado1: Float, lado2: Float): String {
        return if (lado1 == lado2) {
            "Trapecio Isósceles"
        } else {
            "Trapecio Escaleno"
        }
    }

    /**
     * Valida que todas las dimensiones sean positivas y que la base mayor sea mayor que la base menor
     */
    override fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean {
        return baseMayor > 0 &&
                baseMenor > 0 &&
                altura > 0 &&
                lado1 > 0 &&
                lado2 > 0 &&
                baseMayor > baseMenor
    }
}