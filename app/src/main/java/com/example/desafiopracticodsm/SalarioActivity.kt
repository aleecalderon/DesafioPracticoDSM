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

        btnCalcularSalario.setOnClickListener {

            val nombre = etNombreEmpleado.text.toString().trim()
            val salarioTexto = etSalarioBase.text.toString().trim()

            if (nombre.isEmpty()) {
                etNombreEmpleado.error = "Ingrese el nombre del empleado"
                return@setOnClickListener
            }

            if (salarioTexto.isEmpty()) {
                etSalarioBase.error = "Ingrese el salario"
                return@setOnClickListener
            }

            val salario = salarioTexto.toDoubleOrNull()

            if (salario == null || salario <= 0) {
                etSalarioBase.error = "Ingrese un salario válido"
                return@setOnClickListener
            }

            val afp = salario * 0.0725
            val isss = salario * 0.03
            val salarioGravable = salario - afp - isss
            val renta = calcularRenta(salarioGravable)
            val salarioNeto = salario - afp - isss - renta

            tvSalarioBruto.text = "Empleado: $nombre\nSalario bruto: $%.2f".format(salario)
            tvAFP.text = "AFP (7.25%%): $%.2f".format(afp)
            tvISSS.text = "ISSS (3%%): $%.2f".format(isss)
            tvRenta.text = "Renta: $%.2f".format(renta)
            tvSalarioNeto.text = "Salario neto: $%.2f".format(salarioNeto)
        }
        btnRegresarSalario.setOnClickListener {
            finish()
        }

    }
    private fun calcularRenta(salarioGravable: Double): Double {

        return when {
            salarioGravable <= 472.00 -> {
                0.0
            }

            salarioGravable <= 895.24 -> {
                (salarioGravable - 472.00) * 0.10
            }

            salarioGravable <= 2038.10 -> {
                42.32 + (salarioGravable - 895.24) * 0.20
            }

            else -> {
                270.89 + (salarioGravable - 2038.10) * 0.30
            }
        }
    }
}