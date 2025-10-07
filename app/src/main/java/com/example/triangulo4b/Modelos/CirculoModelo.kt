package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoCirculo
import kotlin.math.PI

class CirculoModelo : ContratoCirculo.Modelo {

    /**
     * Calcula el área del círculo
     * Fórmula: área = π × radio²
     */
    override fun area(radio: Float): Float {
        return (PI * radio * radio).toFloat()
    }

    /**
     * Calcula el perímetro (circunferencia) del círculo
     * Fórmula: perímetro = 2 × π × radio
     */
    override fun perimetro(radio: Float): Float {
        return (2 * PI * radio).toFloat()
    }

    /**
     * Calcula el diámetro del círculo
     * Fórmula: diámetro = 2 × radio
     */
    override fun diametro(radio: Float): Float {
        return 2 * radio
    }

    /**
     * Valida que el radio sea positivo
     */
    override fun valida(radio: Float): Boolean {
        return radio > 0
    }
}