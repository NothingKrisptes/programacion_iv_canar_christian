package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Ejercicio: área de un corral con forma de trapecio mediante un botón

fun areaCorralTrapecio(baseMayor: String, baseMenor: String, altura: String): String {
    val bMayor = baseMayor.toDoubleOrNull()
    val bMenor = baseMenor.toDoubleOrNull()
    val h = altura.toDoubleOrNull()

    return if (bMayor != null && bMenor != null && h != null &&
        bMayor > 0.0 && bMenor > 0.0 && h > 0.0
    ) {
        // Fórmula del área del trapecio
        val area = ((bMayor + bMenor) * h) / 2.0
        "Área del corral: %.2f m²".format(area)
    } else {
        "Ingrese valores numéricos mayores que cero"
    }
}

@Composable
fun EjercicioTrapecio() {
    var baseMayor by remember { mutableStateOf("") }
    var baseMenor by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Área del corral trapezoidal del refugio",
            style = MaterialTheme.typography.titleMedium
        )
        OutlinedTextField(
            value = baseMayor,
            onValueChange = { baseMayor = it },
            label = { Text("Base mayor (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = baseMenor,
            onValueChange = { baseMenor = it },
            label = { Text("Base menor (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                resultado = areaCorralTrapecio(baseMayor, baseMenor, altura)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular área del corral")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}