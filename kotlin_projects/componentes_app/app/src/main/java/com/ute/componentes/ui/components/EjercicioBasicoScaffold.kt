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
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }
    val promedio = ((nota1.toDoubleOrNull() ?: 0.0) + (nota2.toDoubleOrNull() ?: 0.0)) / 2

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Calculadora de promedio") })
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
                value = nota1,
                onValueChange = { nota1 = it },
                label = { Text("Nota 1") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            OutlinedTextField(
                value = nota2,
                onValueChange = { nota2 = it },
                label = { Text("Nota 2") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )
            Text(
                if (promedio >= 7.0) "Aprobado ✓ (${"%.2f".format(promedio)})"
                else "Reprobado ✗ (${"%.2f".format(promedio)})"
            )
        }
    }
}