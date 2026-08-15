package com.example.desafiopracticodsm


import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import java.text.DecimalFormat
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

        btnCalcular.setOnClickListener {

            val nombre = etNombre.text.toString().trim()

            if (nombre.isEmpty()) {
                etNombre.error = getString(R.string.error_campo_vacio)
                return@setOnClickListener
            }

            val notasValidas =
                validarNota(etNota1) &&
                        validarNota(etNota2) &&
                        validarNota(etNota3) &&
                        validarNota(etNota4) &&
                        validarNota(etNota5)

            if (!notasValidas) {
                return@setOnClickListener
            }

            val nota1 = etNota1.text.toString().toDouble()
            val nota2 = etNota2.text.toString().toDouble()
            val nota3 = etNota3.text.toString().toDouble()
            val nota4 = etNota4.text.toString().toDouble()
            val nota5 = etNota5.text.toString().toDouble()

            val promedio = calcularPromedio(
                nota1,
                nota2,
                nota3,
                nota4,
                nota5
            )

            val formato = DecimalFormat("0.00")
            val promedioFormateado = formato.format(promedio)

            val estado = if (promedio >= 6.0) {
                getString(R.string.estado_aprobado)
            } else {
                getString(R.string.estado_reprobado)
            }

            tvResultado.text = getString(
                R.string.resultado_promedio,
                nombre,
                promedioFormateado,
                estado
            )

            mostrarNotificacion(promedioFormateado, estado)
        }

        btnRegresar.setOnClickListener {
            finish()
        }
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

    private fun calcularPromedio(
        nota1: Double,
        nota2: Double,
        nota3: Double,
        nota4: Double,
        nota5: Double
    ): Double {

        return (nota1 * 0.10) +
                (nota2 * 0.15) +
                (nota3 * 0.20) +
                (nota4 * 0.25) +
                (nota5 * 0.30)
    }

    private fun mostrarNotificacion(promedio: String, estado: String) {

        val channelId = "resultado_promedio"

        val channel = NotificationChannel(
            channelId,
            getString(R.string.canal_resultado_nombre),
            NotificationManager.IMPORTANCE_DEFAULT
        )

        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                100
            )
            return
        }

        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(getString(R.string.notificacion_titulo))
            .setContentText(
                getString(
                    R.string.notificacion_contenido,
                    promedio,
                    estado
                )
            )
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        NotificationManagerCompat.from(this).notify(1, notification)
    }
}