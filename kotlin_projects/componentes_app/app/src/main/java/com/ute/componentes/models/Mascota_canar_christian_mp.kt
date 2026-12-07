package com.ute.catalogo.model

// Modelo usado por viewmodel/ y ui/ (no venía en los archivos originales)
data class Mascota(
    val id:            Int,
    val nombre:        String,
    val especie:       String,
    val costoAdopcion: Double,
    val edadMeses:     Int,
    val disponible:    Boolean = true
)

val mascotasDeMuestra = listOf(
    Mascota(1, "Firulais", "Perro",  15.0, 24),
    Mascota(2, "Mishi",    "Gato",   10.0, 12),
    Mascota(3, "Copito",   "Conejo",  8.0,  6),
    Mascota(4, "Rocky",    "Perro",  20.0, 36, disponible = false),
    Mascota(5, "Piolín",   "Ave",     5.0,  9),
    Mascota(6, "Luna",     "Gato",   12.0, 18),
)
