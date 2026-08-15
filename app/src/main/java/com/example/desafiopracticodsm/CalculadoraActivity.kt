package com.example.desafiopracticodsm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculadoraActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculadora)

        val etNumero1 = findViewById<EditText>(R.id.etNumero1)
        val etNumero2 = findViewById<EditText>(R.id.etNumero2)

        val btnSuma = findViewById<Button>(R.id.btnSuma)
        val btnResta = findViewById<Button>(R.id.btnResta)

        val btnMultiplicacion = findViewById<Button>(R.id.btnMultiplicacion)
        val btnDivision = findViewById<Button>(R.id.btnDivision)

        val btnExponente = findViewById<Button>(R.id.btnExponente)
        val btnRaiz = findViewById<Button>(R.id.btnRaiz)

        val btnVerHistorial = findViewById<Button>(R.id.btnVerHistorial)

        val btnRegresarCalculadora = findViewById<Button>(R.id.btnRegresarCalculadora)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnSuma.setOnClickListener {

            val numero1 = etNumero1.text.toString().toDoubleOrNull()
            val numero2 = etNumero2.text.toString().toDoubleOrNull()

            if (numero1 == null || numero2 == null) {
                tvResultado.text = "Resultado: ingrese ambos números"
                return@setOnClickListener
            }

            val resultado = numero1 + numero2

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("$numero1 + $numero2 = $resultado")
        }

        btnResta.setOnClickListener {

            val numero1 = etNumero1.text.toString().toDoubleOrNull()
            val numero2 = etNumero2.text.toString().toDoubleOrNull()

            if (numero1 == null || numero2 == null) {
                tvResultado.text = "Resultado: ingrese ambos números"
                return@setOnClickListener
            }

            val resultado = numero1 - numero2

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("$numero1 - $numero2 = $resultado")
        }

        btnMultiplicacion.setOnClickListener {

            val numero1 = etNumero1.text.toString().toDoubleOrNull()
            val numero2 = etNumero2.text.toString().toDoubleOrNull()

            if (numero1 == null || numero2 == null) {
                tvResultado.text = "Resultado: ingrese ambos números"
                return@setOnClickListener
            }

            val resultado = numero1 * numero2

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("$numero1 * $numero2 = $resultado")
        }

        btnDivision.setOnClickListener {

            val numero1 = etNumero1.text.toString().toDoubleOrNull()
            val numero2 = etNumero2.text.toString().toDoubleOrNull()

            if (numero1 == null || numero2 == null) {
                tvResultado.text = "Resultado: ingrese ambos números"
                return@setOnClickListener
            }

            if (numero2 == 0.0) {
                tvResultado.text = "Error: no se puede dividir entre cero"
                return@setOnClickListener
            }

            val resultado = numero1 / numero2

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("$numero1 / $numero2 = $resultado")
        }

        btnExponente.setOnClickListener {

            val numero1 = etNumero1.text.toString().toDoubleOrNull()
            val numero2 = etNumero2.text.toString().toDoubleOrNull()

            if (numero1 == null || numero2 == null) {
                tvResultado.text = "Resultado: ingrese ambos números"
                return@setOnClickListener
            }

            val resultado = Math.pow(numero1, numero2)

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("$numero1 ^ $numero2 = $resultado")
        }

        btnRaiz.setOnClickListener {

            val numero = etNumero1.text.toString().toDoubleOrNull()

            if (numero == null) {
                tvResultado.text = "Resultado: ingrese un número"
                return@setOnClickListener
            }

            if (numero < 0) {
                tvResultado.text = "Error: no se puede calcular la raíz de un número negativo"
                return@setOnClickListener
            }

            val resultado = Math.sqrt(numero)

            tvResultado.text = "Resultado: $resultado"

            guardarOperacion("√$numero = $resultado")
        }

        btnRegresarCalculadora.setOnClickListener {
            finish()
        }

        btnVerHistorial.setOnClickListener {

            val historial = try {
                openFileInput("historial_calculadora.txt")
                    .bufferedReader()
                    .use { it.readText() }
            } catch (e: Exception) {
                ""
            }

            if (historial.isEmpty()) {
                tvResultado.text = "Historial vacío"
            } else {
                tvResultado.text = "Historial:\n\n$historial"
            }
        }
    }

    private fun guardarOperacion(operacion: String) {
        openFileOutput("historial_calculadora.txt", MODE_APPEND).use {
            it.write("$operacion\n".toByteArray())
        }
    }
}