package com.example.actividadfisicaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: ActivityAdapter
    private val listaDeSesiones = mutableListOf<ActivitySession>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazar el RecyclerView
        val rvSesiones = findViewById<RecyclerView>(R.id.rvSesiones)
        adapter = ActivityAdapter(listaDeSesiones)
        rvSesiones.layoutManager = LinearLayoutManager(this)
        rvSesiones.adapter = adapter

        // Enlazar los elementos de la interfaz
        val etNombre = findViewById<EditText>(R.id.etNombreActividad)
        val etDuracion = findViewById<EditText>(R.id.etDuracion)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnIrSensores = findViewById<Button>(R.id.btnIrSensores)

        // Boton Guardar
        btnGuardar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val duracionStr = etDuracion.text.toString()

            if (nombre.isNotEmpty() && duracionStr.isNotEmpty()) {
                val nuevaSesion = ActivitySession(nombre, duracionStr.toInt())
                listaDeSesiones.add(nuevaSesion)
                adapter.notifyItemInserted(listaDeSesiones.size - 1)

                etNombre.text.clear()
                etDuracion.text.clear()
            } else {
                Toast.makeText(this, "Rellena los campos correctamente", Toast.LENGTH_SHORT).show()
            }
        }

        // Boton para ir a la segunda pantalla
        btnIrSensores.setOnClickListener {
            val intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }
    }
}