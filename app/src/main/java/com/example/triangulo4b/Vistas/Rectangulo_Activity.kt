package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Presentadores.RectanguloPresentador
import com.example.triangulo4b.R

class Rectangulo_Activity : AppCompatActivity(), ContratoRectangulo.Vista {

    // Vistas
    private lateinit var edtBase: EditText
    private lateinit var edtAltura: EditText
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button
    private lateinit var btnTipo: Button
    private lateinit var txvRes: TextView

    // Presentador
    private lateinit var presentador: RectanguloPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rectangulo)

        // Inicializar vistas
        edtBase = findViewById(R.id.edtBase)
        edtAltura = findViewById(R.id.edtAltura)
        btnArea = findViewById(R.id.btnArea)
        btnPerimetro = findViewById(R.id.btnPerimetro)
        btnTipo = findViewById(R.id.btnTipo)
        txvRes = findViewById(R.id.txvRes)

        // Inicializar presentador
        presentador = RectanguloPresentador(this)

        // Configurar listeners
        btnArea.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull() ?: 0f
            val altura = edtAltura.text.toString().toFloatOrNull() ?: 0f
            presentador.area(base, altura)
        }

        btnPerimetro.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull() ?: 0f
            val altura = edtAltura.text.toString().toFloatOrNull() ?: 0f
            presentador.perimetro(base, altura)
        }

        btnTipo.setOnClickListener {
            val base = edtBase.text.toString().toFloatOrNull() ?: 0f
            val altura = edtAltura.text.toString().toFloatOrNull() ?: 0f
            presentador.tipo(base, altura)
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