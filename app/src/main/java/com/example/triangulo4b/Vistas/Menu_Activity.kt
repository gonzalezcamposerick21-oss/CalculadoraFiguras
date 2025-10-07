package com.example.triangulo4b.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.R

class Menu_Activity : AppCompatActivity() {

    private lateinit var btnTriangulo: Button
    private lateinit var btnRectangulo: Button
    private lateinit var btnCirculo: Button
    private lateinit var btnTrapecio: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        // Inicializar botones
        btnTriangulo = findViewById(R.id.btnTriangulo)
        btnRectangulo = findViewById(R.id.btnRectangulo)
        btnCirculo = findViewById(R.id.btnCirculo)
        btnTrapecio = findViewById(R.id.btnTrapecio)

        // Configurar listeners para navegar a cada calculadora
        btnTriangulo.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        btnRectangulo.setOnClickListener {
            startActivity(Intent(this, Rectangulo_Activity::class.java))
        }

        btnCirculo.setOnClickListener {
            startActivity(Intent(this, Circulo_Activity::class.java))
        }

        btnTrapecio.setOnClickListener {
            startActivity(Intent(this, Trapecio_Activity::class.java))
        }
    }
}