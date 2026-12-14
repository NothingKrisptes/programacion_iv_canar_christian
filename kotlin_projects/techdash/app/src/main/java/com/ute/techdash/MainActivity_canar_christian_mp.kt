package com.ute.techdash
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.TechDashNavGraphCanar
import com.ute.techdash.ui.ajustes.PantallaAjustesCanar
import com.ute.techdash.ui.hardware.DashboardHardwareCanar
import com.ute.techdash.ui.hardware.PantallaMenuCanar
import com.ute.techdash.ui.hardware.gps.PantallaGPSCanar
import com.ute.techdash.ui.hardware.red.BannerConectividadCanar
import com.ute.techdash.ui.hardware.red.ConectividadRepositoryCanar
import com.ute.techdash.ui.hardware.sensores.PantallaSensoresCanar
import com.ute.techdash.ui.media.PantallaStreamingCanar
import com.ute.techdash.ui.multimedia.PantallaMultimediaCanar
import com.ute.techdash.ui.notificaciones.PantallaConfigFCMCanar
import com.ute.techdash.ui.notificaciones.PantallaNotificacionesLocalesCanar
import com.ute.techdash.ui.permisos.PantallaConPermisoCanar
import com.ute.techdash.ui.permisos.PantallaPermisosCanar
import com.ute.techdash.ui.permisos.SolicitarPermisosMultiplesCanar
import com.ute.techdash.ui.tareas.PantallaTareasCanar
import com.ute.techdash.ui.theme.TechDashThemeCanar

class MainActivityCanar : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechDashThemeCanar {
                // ◀ CAMBIA AQUÍ para probar cada pantalla del Refugio Huellitas:
                // (deja SOLO una línea activa; descomenta la que quieras ver)
                // TechDashNavGraphCanar()           // <-- Tu navegación anterior queda guardada aquí
                TechDashAppCanar()                   // ← activo: panel + GPS + sensores + streaming con banner de red
                // PantallaGPSCanar()                // Refugio cercano (GPS)
                // PantallaSensoresCanar()           // Actividad de la mascota y luz ambiente
                // PantallaStreamingCanar()          // Videos y audio de adopción
                // DashboardHardwareCanar()          // Panel de hardware
                // PantallaAjustesCanar()            // Ajustes del adoptante
                // PantallaTareasCanar()             // Tareas de cuidado (Room)
                // PantallaMultimediaCanar()         // Fotos y videos de mascotas
                // PantallaNotificacionesLocalesCanar() // Recordatorios locales
                // PantallaConfigFCMCanar()          // Notificaciones push (FCM)
                // PantallaPermisosCanar()           // Permisos
                // PantallaConPermisoCanar()         // Permiso de cámara
                // SolicitarPermisosMultiplesCanar() // Permisos múltiples
            }
        }
    }
}

@Composable
fun TechDashAppCanar() {
    val navController = rememberNavController()
    val contexto = LocalContext.current
    val repositorioRed = remember { ConectividadRepositoryCanar(contexto) }

    // El banner de red envuelve toda la app
    Column {
        BannerConectividadCanar(repositorioRed)

        NavHost(navController, startDestination = "dashboard") {
            composable("dashboard") { PantallaDashboardCanar(navController) }
            composable("gps")       { PantallaGPSCanar() }
            composable("sensores")  { PantallaSensoresCanar() }
            composable("streaming") { PantallaStreamingCanar() }
            // ◀ Descomenta una ruta (y su tarjeta en PantallaDashboardCanar) para activarla:
            // composable("hardware")       { DashboardHardwareCanar() }
            // composable("ajustes")        { PantallaAjustesCanar() }
            // composable("tareas")         { PantallaTareasCanar() }
            // composable("multimedia")     { PantallaMultimediaCanar() }
            // composable("notificaciones") { PantallaNotificacionesLocalesCanar() }
            // composable("fcm")            { PantallaConfigFCMCanar() }
            // composable("permisos")       { PantallaPermisosCanar() }
            // composable("permiso_camara") { PantallaConPermisoCanar() }
            // composable("permisos_multiples") { SolicitarPermisosMultiplesCanar() }
            // composable("menu")           { PantallaMenuCanar(navController) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDashboardCanar(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Refugio Huellitas", fontWeight = FontWeight.Bold) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            TarjetaModuloCanar(
                titulo = "Refugio cercano",
                subtitulo = "Tu ubicación para visitar a tu mascota",
                icono = Icons.Default.LocationOn,
                color = MaterialTheme.colorScheme.primaryContainer,
                onClick = { navController.navigate("gps") }
            )
            TarjetaModuloCanar(
                titulo = "Actividad de la mascota",
                subtitulo = "Acelerómetro, giroscopio y luz ambiente",
                icono = Icons.Default.Sensors,
                color = MaterialTheme.colorScheme.secondaryContainer,
                onClick = { navController.navigate("sensores") }
            )
            TarjetaModuloCanar(
                titulo = "Videos y audio de adopción",
                subtitulo = "Streaming sobre cuidado de mascotas",
                icono = Icons.Default.PlayCircle,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                onClick = { navController.navigate("streaming") }
            )
            // ◀ Tarjetas extra: descomenta junto con su ruta en el NavHost de TechDashAppCanar
            // TarjetaModuloCanar(
            //     titulo = "Tareas de cuidado",
            //     subtitulo = "Alimentar, vacunar y pasear",
            //     icono = Icons.Default.PlayCircle,   // cambia el ícono si quieres
            //     color = MaterialTheme.colorScheme.primaryContainer,
            //     onClick = { navController.navigate("tareas") }
            // )
            // TarjetaModuloCanar(
            //     titulo = "Ajustes del adoptante",
            //     subtitulo = "Preferencias y notificaciones",
            //     icono = Icons.Default.Sensors,      // cambia el ícono si quieres
            //     color = MaterialTheme.colorScheme.secondaryContainer,
            //     onClick = { navController.navigate("ajustes") }
            // )
        }
    }
}

@Composable
private fun TarjetaModuloCanar(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    ElevatedCard(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Icon(icono, null, modifier = Modifier.size(28.dp))
            }
            Column {
                Text(
                    text = titulo,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = subtitulo,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}