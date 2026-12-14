package com.ute.techdash.ui.notificaciones
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.ute.techdash.notificaciones.NotificacionesHelperCanar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaNotificacionesLocalesCanar() {
    val context = LocalContext.current
    var permisoNotif by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            } else {
                true
            }
        )
    }
    var progreso by remember { mutableStateOf(0) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { permisoNotif = it }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Recordatorios de cuidado",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Permiso (recordatorios de alimentación, vacunas y paseos)
            if (!permisoNotif) {
                item {
                    ElevatedCard(
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Activa las notificaciones para recibir recordatorios de cuidado",
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Button(
                                onClick = {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    }
                                }
                            ) {
                                Text("Conceder")
                            }
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        NotificacionesHelperCanar.simple(
                            context,
                            1,
                            "Hora de alimentar a Firulais",
                            "Es hora de la comida de Firulais."
                        )
                    },
                    enabled = permisoNotif,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Recordatorio simple")
                }
            }

            item {
                Button(
                    onClick = {
                        NotificacionesHelperCanar.expandible(
                            context,
                            2,
                            "Vacuna de Mishi",
                            "Toca para ver los detalles...",
                            "Mishi tiene programada su vacuna anual. " +
                                    "Lleva su cartilla de vacunación y llega 10 minutos antes " +
                                    "a la veterinaria del refugio para la revisión previa."
                        )
                    },
                    enabled = permisoNotif,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Recordatorio expandible")
                }
            }

            item {
                Button(
                    onClick = {
                        NotificacionesHelperCanar.conBotones(
                            context,
                            3,
                            "Recordatorio de cuidado",
                            "¿Ya paseaste a Rocky?",
                            tareaId = 42
                        )
                    },
                    enabled = permisoNotif,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Recordatorio con botones")
                }
            }

            item {
                Column {
                    Text(
                        text = "Progreso: $progreso%",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Slider(
                        value = progreso.toFloat(),
                        onValueChange = {
                            progreso = it.toInt()
                            NotificacionesHelperCanar.conProgreso(
                                context,
                                4,
                                "Descargando fotos de las mascotas...",
                                progreso,
                                completa = progreso >= 100
                            )
                        },
                        valueRange = 0f..100f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}