package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

// Ejercicio básico: lista de números, par o impar
@Composable
fun EjercicioBasicoLazyColumn() {
    val numeros = (1..1000).toList()

    LazyColumn(
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(numeros) { numero ->
            // Condicional simple por cada elemento de la lista
            val esPar = numero % 2 == 0
            Text(
                text  = "$numero → ${if (esPar) "Par" else "Impar"}",
                color = if (esPar) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
        }
    }
}