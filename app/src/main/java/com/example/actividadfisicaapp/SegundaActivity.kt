package com.example.actividadfisicaapp

import android.graphics.Color
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import kotlin.math.sqrt

class SegundaActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var acelerometro: Sensor? = null
    private lateinit var tvEstado: TextView
    private lateinit var layoutFondo: ConstraintLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda)

        tvEstado = findViewById(R.id.tvEstadoMovimiento)
        layoutFondo = findViewById(R.id.layoutSegunda)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)

        // Inicializar el gestor de sensores
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        // Buscar el acelerómetro físico del dispositivo
        acelerometro = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        btnFinalizar.setOnClickListener {
            finish() // Cierra esta pantalla y vuelve a la anterior
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event != null) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            // Calcular la aceleración total
            val magnitud = sqrt(x * x + y * y + z * z)

            // Logica para determinar el tipo de movimiento
            // 9.8 es la gravedad normal
            when {
                magnitud < 11 -> {
                    tvEstado.text = "Sin movimiento"
                    layoutFondo.setBackgroundColor(Color.WHITE)
                }
                magnitud < 16 -> {
                    tvEstado.text = "Movimiento suave"
                    layoutFondo.setBackgroundColor(Color.YELLOW)
                }
                else -> {
                    tvEstado.text = "Movimiento intenso"
                    layoutFondo.setBackgroundColor(Color.RED)
                }
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}

    // Registrar el sensor al abrir la pantalla
    override fun onResume() {
        super.onResume()
        acelerometro?.let {
            sensorManager.registerListener(this, it, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    // Desactivar el sensor al salir para no gastar batería
    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }
}