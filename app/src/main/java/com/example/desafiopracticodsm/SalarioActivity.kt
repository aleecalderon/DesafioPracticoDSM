package com.example.desafiopracticodsm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SalarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_salario)

        val etNombreEmpleado = findViewById<EditText>(R.id.etNombreEmpleado)
        val etSalarioBase = findViewById<EditText>(R.id.etSalarioBase)

        val btnCalcularSalario = findViewById<Button>(R.id.btnCalcularSalario)
        val btnRegresarSalario = findViewById<Button>(R.id.btnRegresarSalario)

        val tvSalarioBruto = findViewById<TextView>(R.id.tvSalarioBruto)
        val tvAFP = findViewById<TextView>(R.id.tvAFP)
        val tvISSS = findViewById<TextView>(R.id.tvISSS)
        val tvRenta = findViewById<TextView>(R.id.tvRenta)
        val tvSalarioNeto = findViewById<TextView>(R.id.tvSalarioNeto)

        btnRegresarSalario.setOnClickListener {
            finish()
        }
    }
}