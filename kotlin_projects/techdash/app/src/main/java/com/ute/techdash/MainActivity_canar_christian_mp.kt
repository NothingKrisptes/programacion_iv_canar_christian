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
import com.ute.techdash.ui.TechDashNavGraph
import com.ute.techdash.ui.ajustes.PantallaAjustes
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.PantallaMenu
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.red.BannerConectividad
import com.ute.techdash.ui.hardware.red.ConectividadRepository
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.media.PantallaStreaming
import com.ute.techdash.ui.multimedia.PantallaMultimedia
import com.ute.techdash.ui.notificaciones.PantallaConfigFCM
import com.ute.techdash.ui.notificaciones.PantallaNotificacionesLocales
import com.ute.techdash.ui.permisos.PantallaConPermiso
import com.ute.techdash.ui.permisos.PantallaPermisos
import com.ute.techdash.ui.permisos.SolicitarPermisosMultiples
import com.ute.techdash.ui.tareas.PantallaTareas
import com.ute.techdash.ui.theme.TechDashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechDashTheme {
                // ◀ CAMBIA AQUÍ para probar cada pantalla del Refugio Huellitas:
                // (deja SOLO una línea activa; descomenta la que quieras ver)
                // TechDashNavGraph()                // <-- Tu navegación anterior queda guardada aquí
                TechDashApp()                        // ← activo: panel + GPS + sensores + streaming con banner de red
                // PantallaGPS()                     // Refugio cercano (GPS)
                // PantallaSensores()                // Actividad de la mascota y luz ambiente
                // PantallaStreaming()               // Videos y audio de adopción
                // DashboardHardware()               // Panel de hardware
                // PantallaAjustes()                 // Ajustes del adoptante
                // PantallaTareas()                  // Tareas de cuidado (Room)
                // PantallaMultimedia()              // Fotos y videos de mascotas
                // PantallaNotificacionesLocales()   // Recordatorios locales
                // PantallaConfigFCM()               // Notificaciones push (FCM)
                // PantallaPermisos()                // Permisos
                // PantallaConPermiso()              // Permiso de cámara
                // SolicitarPermisosMultiples()      // Permisos múltiples
            }
        }
    }
}

@Composable
fun TechDashApp() {
    val navController = rememberNavController()
    val contexto = LocalContext.current
    val repositorioRed = remember { ConectividadRepository(contexto) }

    // El banner de red envuelve toda la app
    Column {
        BannerConectividad(repositorioRed)

        NavHost(navController, startDestination = "dashboard") {
            composable("dashboard") { PantallaDashboard(navController) }
            composable("gps")       { PantallaGPS() }
            composable("sensores")  { PantallaSensores() }
            composable("streaming") { PantallaStreaming() }
            // ◀ Descomenta una ruta (y su tarjeta en PantallaDashboard) para activarla:
            // composable("hardware")       { DashboardHardware() }
            // composable("ajustes")        { PantallaAjustes() }
            // composable("tareas")         { PantallaTareas() }
            // composable("multimedia")     { PantallaMultimedia() }
            // composable("notificaciones") { PantallaNotificacionesLocales() }
            // composable("fcm")            { PantallaConfigFCM() }
            // composable("permisos")       { PantallaPermisos() }
            // composable("permiso_camara") { PantallaConPermiso() }
            // composable("permisos_multiples") { SolicitarPermisosMultiples() }
            // composable("menu")           { PantallaMenu(navController) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDashboard(navController: NavController) {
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
            TarjetaModulo(
                titulo = "Refugio cercano",
                subtitulo = "Tu ubicación para visitar a tu mascota",
                icono = Icons.Default.LocationOn,
                color = MaterialTheme.colorScheme.primaryContainer,
                onClick = { navController.navigate("gps") }
            )
            TarjetaModulo(
                titulo = "Actividad de la mascota",
                subtitulo = "Acelerómetro, giroscopio y luz ambiente",
                icono = Icons.Default.Sensors,
                color = MaterialTheme.colorScheme.secondaryContainer,
                onClick = { navController.navigate("sensores") }
            )
            TarjetaModulo(
                titulo = "Videos y audio de adopción",
                subtitulo = "Streaming sobre cuidado de mascotas",
                icono = Icons.Default.PlayCircle,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                onClick = { navController.navigate("streaming") }
            )
            // ◀ Tarjetas extra: descomenta junto con su ruta en el NavHost de TechDashApp
            // TarjetaModulo(
            //     titulo = "Tareas de cuidado",
            //     subtitulo = "Alimentar, vacunar y pasear",
            //     icono = Icons.Default.PlayCircle,   // cambia el ícono si quieres
            //     color = MaterialTheme.colorScheme.primaryContainer,
            //     onClick = { navController.navigate("tareas") }
            // )
            // TarjetaModulo(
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
private fun TarjetaModulo(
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