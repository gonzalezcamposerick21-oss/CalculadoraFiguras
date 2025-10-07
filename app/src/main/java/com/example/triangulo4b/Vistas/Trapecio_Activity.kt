package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.Contratos.ContratoTrapecio
import com.example.triangulo4b.Presentadores.TrapecioPresentador
import com.example.triangulo4b.R

class Trapecio_Activity : AppCompatActivity(), ContratoTrapecio.Vista {

    // Vistas
    private lateinit var edtBaseMayor: EditText
    private lateinit var edtBaseMenor: EditText
    private lateinit var edtAltura: EditText
    private lateinit var edtLado1: EditText
    private lateinit var edtLado2: EditText
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button
    private lateinit var btnTipo: Button
    private lateinit var txvRes: TextView

    // Presentador
    private lateinit var presentador: TrapecioPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trapecio)

        // Inicializar vistas
        edtBaseMayor = findViewById(R.id.edtBaseMayor)
        edtBaseMenor = findViewById(R.id.edtBaseMenor)
        edtAltura = findViewById(R.id.edtAltura)
        edtLado1 = findViewById(R.id.edtLado1)
        edtLado2 = findViewById(R.id.edtLado2)
        btnArea = findViewById(R.id.btnArea)
        btnPerimetro = findViewById(R.id.btnPerimetro)
        btnTipo = findViewById(R.id.btnTipo)
        txvRes = findViewById(R.id.txvRes)

        // Inicializar presentador
        presentador = TrapecioPresentador(this)

        // Configurar listeners
        btnArea.setOnClickListener {
            val baseMayor = edtBaseMayor.text.toString().toFloatOrNull() ?: 0f
            val baseMenor = edtBaseMenor.text.toString().toFloatOrNull() ?: 0f
            val altura = edtAltura.text.toString().toFloatOrNull() ?: 0f
            presentador.area(baseMayor, baseMenor, altura)
        }

        btnPerimetro.setOnClickListener {
            val baseMayor = edtBaseMayor.text.toString().toFloatOrNull() ?: 0f
            val baseMenor = edtBaseMenor.text.toString().toFloatOrNull() ?: 0f
            val lado1 = edtLado1.text.toString().toFloatOrNull() ?: 0f
            val lado2 = edtLado2.text.toString().toFloatOrNull() ?: 0f
            presentador.perimetro(baseMayor, baseMenor, lado1, lado2)
        }

        btnTipo.setOnClickListener {
            val lado1 = edtLado1.text.toString().toFloatOrNull() ?: 0f
            val lado2 = edtLado2.text.toString().toFloatOrNull() ?: 0f
            presentador.tipo(lado1, lado2)
        }
    }

    // Implementación de métodos del contrato Vista
    override fun showArea(area: Float) {
        txvRes.text = "Área: %.2f".format(area)
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text = "Perímetro: %.2f".format(perimetro)
    }

    override fun showTipo(tipo: String) {
        txvRes.text = "Tipo: $tipo"
    }

    override fun showError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        txvRes.text = "Resultado: "
    }
}