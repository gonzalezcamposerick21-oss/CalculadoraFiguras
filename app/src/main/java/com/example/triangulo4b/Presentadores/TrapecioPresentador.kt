package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoTrapecio
import com.example.triangulo4b.Modelos.TrapecioModelo

class TrapecioPresentador(private val vista: ContratoTrapecio.Vista) : ContratoTrapecio.Presentador {

    private val modelo = TrapecioModelo()

    override fun area(baseMayor: Float, baseMenor: Float, altura: Float) {
        // Para calcular área solo necesitamos las bases y la altura
        if (baseMayor <= 0 || baseMenor <= 0 || altura <= 0) {
            vista.showError("La base mayor, base menor y altura deben ser mayores a 0")
            return
        }

        if (baseMayor <= baseMenor) {
            vista.showError("La base mayor debe ser mayor que la base menor")
            return
        }

        // Calcular y mostrar el área
        val resultado = modelo.area(baseMayor, baseMenor, altura)
        vista.showArea(resultado)
    }

    override fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float) {
        // Validar que todas las dimensiones sean válidas
        if (baseMayor <= 0 || baseMenor <= 0 || lado1 <= 0 || lado2 <= 0) {
            vista.showError("Todas las medidas deben ser mayores a 0")
            return
        }

        if (baseMayor <= baseMenor) {
            vista.showError("La base mayor debe ser mayor que la base menor")
            return
        }

        // Calcular y mostrar el perímetro
        val resultado = modelo.perimetro(baseMayor, baseMenor, lado1, lado2)
        vista.showPerimetro(resultado)
    }

    override fun tipo(lado1: Float, lado2: Float) {
        // Validar que los lados sean válidos
        if (lado1 <= 0 || lado2 <= 0) {
            vista.showError("Los lados deben ser mayores a 0")
            return
        }

        // Determinar y mostrar el tipo
        val resultado = modelo.tipo(lado1, lado2)
        vista.showTipo(resultado)
    }
}