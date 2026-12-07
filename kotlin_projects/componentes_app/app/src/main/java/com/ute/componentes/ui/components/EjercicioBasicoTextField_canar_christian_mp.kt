package com.ute.componentes.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ejercicio básico: promedio de dos visitas de evaluación con condicional
@Composable
fun EjercicioBasicoTextField() {
    var visita1 by remember { mutableStateOf("") }
    var visita2 by remember { mutableStateOf("") }

    // toDoubleOrNull() evita que la app truene si el campo está vacío o
    // tiene texto no numérico — devuelve null y usamos 0.0 como respaldo
    val p1 = visita1.toDoubleOrNull() ?: 0.0
    val p2 = visita2.toDoubleOrNull() ?: 0.0
    val promedio = (p1 + p2) / 2
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Evaluación del adoptante", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = visita1,
            onValueChange = { visita1 = it },
            label = { Text("Puntaje visita 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = visita2,
            onValueChange = { visita2 = it },
            label = { Text("Puntaje visita 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Text("Promedio: %.2f".format(promedio))
        // Condicional simple: el texto y el color dependen del valor calculado
        Text(
            text  = if (promedio >= 7.0) "Apto para adoptar ✓" else "No apto todavía ✗",
            color = if (promedio >= 7.0) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.error
        )
    }
}
