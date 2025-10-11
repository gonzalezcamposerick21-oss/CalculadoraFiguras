package com.example.triangulo4b

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.triangulo4b.Vistas.Circulo_Activity
import com.example.triangulo4b.Vistas.Rectangulo_Activity
import com.example.triangulo4b.Vistas.Trapecio_Activity
import com.example.triangulo4b.Vistas.Triangulo_Activity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerFiguras: Spinner
    private lateinit var btnCalcular: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        spinnerFiguras = findViewById(R.id.spinnerFiguras)
        btnCalcular = findViewById(R.id.btnCalcular)

        // Crear el array de opciones (4 figuras)
        val figuras = arrayOf(
            "Seleccione una figura",
            "Triángulo",
            "Rectángulo",
            "Círculo",
            "Trapecio"
        )

        // Crear y asignar el adaptador
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, figuras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFiguras.adapter = adapter

        // Configurar el botón para navegar según la selección
        btnCalcular.setOnClickListener {
            val posicion = spinnerFiguras.selectedItemPosition

            if (posicion == 0) {
                // No ha seleccionado nada
                android.widget.Toast.makeText(
                    this,
                    "Por favor selecciona una figura",
                    android.widget.Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val figuraSeleccionada = spinnerFiguras.selectedItem.toString()

            // Usar Intent para navegar a cada Activity
            when (figuraSeleccionada) {
                "Triángulo" -> startActivity(Intent(this, Triangulo_Activity::class.java))
                "Rectángulo" -> startActivity(Intent(this, Rectangulo_Activity::class.java))
                "Círculo" -> startActivity(Intent(this, Circulo_Activity::class.java))
                "Trapecio" -> startActivity(Intent(this, Trapecio_Activity::class.java))
            }
        }
    }
}