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

fun calcularAdopcion(
    costoTexto: String,
    cantidadTexto: String,
    tipoAdoptanteTexto: String
): String {
    val costo = costoTexto.toDoubleOrNull()
    val cantidad = cantidadTexto.toIntOrNull()
    val tipoAdoptante = tipoAdoptanteTexto.toIntOrNull()

    if (costo == null || cantidad == null || costo <= 0.0 || cantidad <= 0) {
        return "Ingrese el costo (número) y la cantidad de mascotas (entero) mayores que cero"
    }

    if (tipoAdoptante == null || tipoAdoptante !in 1..3) {
        return "Tipo de adoptante inválido. Use 1 (Normal), 2 (Voluntario) o 3 (Donante)"
    }

    val subtotal = costo * cantidad

    var porcentajeDescuento = when (tipoAdoptante) {
        1 -> 0.0
        2 -> 0.05
        3 -> 0.15
        else -> 0.0
    }

    if (subtotal > 200.0) {
        porcentajeDescuento += 0.05
    }

    val descuentoAplicado = subtotal * porcentajeDescuento
    val totalFinal = subtotal - descuentoAplicado

    return "Subtotal: $%.2f\nDescuento aplicado: $%.2f\nTotal a pagar: $%.2f".format(
        subtotal,
        descuentoAplicado,
        totalFinal
    )
}

@Composable
fun EjercicioDescuentoCompra() {
    var costoMascota by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var tipoAdoptante by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Calculadora de descuento de adopción",
            style = MaterialTheme.typography.titleMedium
        )
        OutlinedTextField(
            value = costoMascota,
            onValueChange = { costoMascota = it },
            label = { Text("Costo de adopción por mascota") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Decimal
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = cantidad,
            onValueChange = { cantidad = it },
            label = { Text("Cantidad de mascotas") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = tipoAdoptante,
            onValueChange = { tipoAdoptante = it },
            label = { Text("Tipo de adoptante (1=Normal, 2=Voluntario, 3=Donante)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                resultado = calcularAdopcion(costoMascota, cantidad, tipoAdoptante)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular adopción")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}