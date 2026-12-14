package com.ute.techdash.notificaciones
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

// Recibe las acciones de los botones de los recordatorios de cuidado
class AccionesNotificacionReceiverCanar : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val tareaId = intent.getIntExtra("tarea_id", -1)
        val notifId = intent.getIntExtra("notif_id", -1)

        when (intent.action) {
            "COMPLETAR_TAREA" -> {
                // Aquí actualizarías la BD con Room
                println("Tarea de cuidado $tareaId marcada como completada desde el recordatorio")
                NotificacionesHelperCanar.cancelar(context, notifId)
            }
            "ELIMINAR_TAREA"  -> {
                println("Tarea de cuidado $tareaId eliminada desde el recordatorio")
                NotificacionesHelperCanar.cancelar(context, notifId)
            }
        }
    }
}