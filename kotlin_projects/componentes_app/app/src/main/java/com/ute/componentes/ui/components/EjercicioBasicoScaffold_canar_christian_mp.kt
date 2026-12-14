package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioBasicoScaffold() {
    var visita1 by remember { mutableStateOf("") }
    var visita2 by remember { mutableStateOf("") }
    val promedio = ((visita1.toDoubleOrNull() ?: 0.0) + (visita2.toDoubleOrNull() ?: 0.0)) / 2

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Evaluación del adoptante") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = visita1,
                onValueChange = { visita1 = it },
                label = { Text("Puntaje visita 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            OutlinedTextField(
                value = visita2,
                onValueChange = { visita2 = it },
                label = { Text("Puntaje visita 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            Text(
                if (promedio >= 7.0) "Apto para adoptar ✓ (${"%.2f".format(promedio)})"
                else "No apto todavía ✗ (${"%.2f".format(promedio)})"
            )
        }
    }
}
