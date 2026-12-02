package com.example.proyectopuc_v10.model

data class ProyectoCim(
    val id: Int,
    val titulo: String,
    val areaTematica: String,
    val descripcion: String,
    val liderInvestigacion: String,
    val anio: Int,
    val institucionFinanciadora: String = "CIM UC"
)