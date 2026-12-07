package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp

// Ejercicio básico: jaulas del refugio numeradas, par (perros) o impar (gatos)
@Composable
fun EjercicioBasicoLazyColumn() {
    val jaulas = (1..1000).toList()

    LazyColumn(
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(jaulas) { jaula ->
            // Condicional simple por cada elemento de la lista
            val esPar = jaula % 2 == 0
            Text(
                text  = "Jaula $jaula → ${if (esPar) "Par (perros)" else "Impar (gatos)"}",
                color = if (esPar) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error
            )
        }
    }
}
