package com.ute.techdash.notificaciones
import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.graphics.Color
import android.os.Build

// Identificadores de canales — constantes en un objeto
object CanalNotificacionCanar {
    const val GENERAL       = "canal_general"
    const val RECORDATORIOS = "canal_recordatorios"
    const val DESCARGAS     = "canal_descargas"
    const val ALERTAS       = "canal_alertas"
}

fun crearCanalesNotificacionCanar(context: Context) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

    val manager = context.getSystemService(
        Context.NOTIFICATION_SERVICE
    ) as NotificationManager

    val canales = listOf(
        NotificationChannel(
            CanalNotificacionCanar.GENERAL,
            "General",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Avisos generales de Refugio Huellitas"
        },

        NotificationChannel(
            CanalNotificacionCanar.RECORDATORIOS,
            "Recordatorios",
            NotificationManager.IMPORTANCE_HIGH   // ← cabecera + sonido
        ).apply {
            description    = "Recordatorios de cuidado: alimentar, vacunas y paseos"
            enableVibration(true)
        },

        NotificationChannel(
            CanalNotificacionCanar.DESCARGAS,
            "Descargas",
            NotificationManager.IMPORTANCE_LOW    // ← sin sonido
        ).apply {
            description = "Progreso de descargas de fotos y videos de las mascotas"
        },

        NotificationChannel(
            CanalNotificacionCanar.ALERTAS,
            "Alertas urgentes",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description    = "Alertas urgentes sobre las mascotas del refugio"
            enableLights(true)
            lightColor     = Color.RED
            enableVibration(true)
        }
    )

    canales.forEach { manager.createNotificationChannel(it) }
}

// Llamar en Application.onCreate() o en MainActivity.onCreate()
class MiAppCanar : Application() {
    override fun onCreate() {
        super.onCreate()
        crearCanalesNotificacionCanar(this)
    }
}