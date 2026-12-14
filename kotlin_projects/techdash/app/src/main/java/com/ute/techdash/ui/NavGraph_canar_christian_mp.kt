package com.ute.techdash.ui
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.ajustes.PantallaAjustesCanar
import com.ute.techdash.ui.hardware.DashboardHardwareCanar
import com.ute.techdash.ui.hardware.gps.PantallaGPSCanar
import com.ute.techdash.ui.hardware.sensores.PantallaSensoresCanar
import com.ute.techdash.ui.tareas.PantallaTareasCanar

// Grafo de navegación del Refugio Huellitas
@Composable
fun TechDashNavGraphCanar() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard") { PantallaDashboardCanar(navController) }
        composable("gps")       { PantallaGPSCanar() }
        composable("sensores")  { PantallaSensoresCanar() }
        composable("hardware")  { DashboardHardwareCanar() }
        composable("ajustes")   { PantallaAjustesCanar() }
        composable("tareas")    { PantallaTareasCanar() }    // ← tareas de cuidado de mascotas (p19)
    }
}