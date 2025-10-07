package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Modelos.RectanguloModelo

class RectanguloPresentador(private val vista: ContratoRectangulo.Vista) : ContratoRectangulo.Presentador {

    private val modelo = RectanguloModelo()

    override fun area(base: Float, altura: Float) {
        // Validar que las dimensiones sean válidas
        if (!modelo.valida(base, altura)) {
            vista.showError("La base y la altura deben ser mayores a 0")
            return
        }

        // Calcular y mostrar el área
        val resultado = modelo.area(base, altura)
        vista.showArea(resultado)
    }

    override fun perimetro(base: Float, altura: Float) {
        // Validar que las dimensiones sean válidas
        if (!modelo.valida(base, altura)) {
            vista.showError("La base y la altura deben ser mayores a 0")
            return
        }

        // Calcular y mostrar el perímetro
        val resultado = modelo.perimetro(base, altura)
        vista.showPerimetro(resultado)
    }

    override fun tipo(base: Float, altura: Float) {
        // Validar que las dimensiones sean válidas
        if (!modelo.valida(base, altura)) {
            vista.showError("La base y la altura deben ser mayores a 0")
            return
        }

        // Determinar y mostrar el tipo
        val resultado = modelo.tipo(base, altura)
        vista.showTipo(resultado)
    }
}