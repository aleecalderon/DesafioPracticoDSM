package com.example.desafiopracticodsm

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class PromedioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_promedio)

        val etNombre = findViewById<EditText>(R.id.etNombreEstudiante)
        val etNota1 = findViewById<EditText>(R.id.etNota1)
        val etNota2 = findViewById<EditText>(R.id.etNota2)
        val etNota3 = findViewById<EditText>(R.id.etNota3)
        val etNota4 = findViewById<EditText>(R.id.etNota4)
        val etNota5 = findViewById<EditText>(R.id.etNota5)

        val btnCalcular = findViewById<Button>(R.id.btnCalcularPromedio)
        val tvResultado = findViewById<TextView>(R.id.tvResultadoPromedio)
        val btnRegresar = findViewById<Button>(R.id.btnRegresarMenu)
    }

    private fun validarNota(editText: EditText): Boolean {
        val texto = editText.text.toString().trim()

        if (texto.isEmpty()) {
            editText.error = getString(R.string.error_campo_vacio)
            return false
        }

        val nota = texto.toDoubleOrNull()

        if (nota == null || nota < 0 || nota > 10) {
            editText.error = getString(R.string.error_nota)
            return false
        }

        return true
    }
}