package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Modelos.CirculoModelo

class CirculoPresentador(private val vista: ContratoCirculo.Vista) : ContratoCirculo.Presentador {

    private val modelo = CirculoModelo()

    override fun area(radio: Float) {
        // Validar que el radio sea válido
        if (!modelo.valida(radio)) {
            vista.showError("El radio debe ser mayor a 0")
            return
        }

        // Calcular y mostrar el área
        val resultado = modelo.area(radio)
        vista.showArea(resultado)
    }

    override fun perimetro(radio: Float) {
        // Validar que el radio sea válido
        if (!modelo.valida(radio)) {
            vista.showError("El radio debe ser mayor a 0")
            return
        }

        // Calcular y mostrar el perímetro
        val resultado = modelo.perimetro(radio)
        vista.showPerimetro(resultado)
    }

    override fun diametro(radio: Float) {
        // Validar que el radio sea válido
        if (!modelo.valida(radio)) {
            vista.showError("El radio debe ser mayor a 0")
            return
        }

        // Calcular y mostrar el diámetro
        val resultado = modelo.diametro(radio)
        vista.showDiametro(resultado)
    }
}