package com.ute.componentes.models

// Modelo usado por los Paso01–Paso06 de components (no venía en los archivos originales)
data class Adoptante(
    val id:       Int,
    val nombre:   String,
    val email:    String,
    val telefono: String,
    val favorito: Boolean = false
)

val adoptantesDeMuestra = listOf(
    Adoptante(1, "Ana Torres",     "ana.torres@gmail.com",    "+593 99 111 2222", favorito = true),
    Adoptante(2, "Luis Mendoza",   "luis.mendoza@gmail.com",  "+593 98 333 4444"),
    Adoptante(3, "Carla Vega",     "carla.vega@gmail.com",    "+593 99 555 6666", favorito = true),
    Adoptante(4, "Pedro Salazar",  "pedro.salazar@gmail.com", "+593 97 777 8888"),
    Adoptante(5, "Sofía Andrade",  "sofia.andrade@gmail.com", "+593 96 999 0000"),
    Adoptante(6, "Christian Cañar","christian.canar@gmail.com","+593 95 123 4567", favorito = true),
)
