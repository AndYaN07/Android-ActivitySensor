package com.example.actividadfisicaapp

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class ActivitySession(
    val nombre: String,
    val duracion: Int,
    val fecha: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
)