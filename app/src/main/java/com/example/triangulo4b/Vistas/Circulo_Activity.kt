package com.example.triangulo4b.Vistas

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Presentadores.CirculoPresentador
import com.example.triangulo4b.R

class Circulo_Activity : AppCompatActivity(), ContratoCirculo.Vista {

    // Vistas
    private lateinit var edtRadio: EditText
    private lateinit var btnArea: Button
    private lateinit var btnPerimetro: Button
    private lateinit var btnDiametro: Button
    private lateinit var txvRes: TextView

    // Presentador
    private lateinit var presentador: CirculoPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circulo)

        // Inicializar vistas
        edtRadio = findViewById(R.id.edtRadio)
        btnArea = findViewById(R.id.btnArea)
        btnPerimetro = findViewById(R.id.btnPerimetro)
        btnDiametro = findViewById(R.id.btnDiametro)
        txvRes = findViewById(R.id.txvRes)

        // Inicializar presentador
        presentador = CirculoPresentador(this)

        // Configurar listeners
        btnArea.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull() ?: 0f
            presentador.area(radio)
        }

        btnPerimetro.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull() ?: 0f
            presentador.perimetro(radio)
        }

        btnDiametro.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull() ?: 0f
            presentador.diametro(radio)
        }
    }

    // Implementación de métodos del contrato Vista
    override fun showArea(area: Float) {
        txvRes.text = "Área: %.2f".format(area)
    }

    override fun showPerimetro(perimetro: Float) {
        txvRes.text = "Perímetro: %.2f".format(perimetro)
    }

    override fun showDiametro(diametro: Float) {
        txvRes.text = "Diámetro: %.2f".format(diametro)
    }

    override fun showError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        txvRes.text = "Resultado: "
    }
}