package com.ute.techdash.notificaciones
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.firebase.messaging.FirebaseMessaging
import com.ute.techdash.utils.PreferenciasRepositoryCanar
import kotlinx.coroutines.tasks.await

class TokenFcmRepositoryCanar(
    private val preferencias: PreferenciasRepositoryCanar  // DataStore de página 19
) {
    private val tokenKey = stringPreferencesKey("fcm_token")

    // Obtener token actual
    suspend fun obtenerToken(): String? {
        return try {
            FirebaseMessaging.getInstance().token.await()
        } catch (e: Exception) {
            null
        }
    }

    // Suscribirse a un topic (ej: nuevas mascotas, estado de adopciones)
    suspend fun suscribirA(topic: String) {
        try {
            FirebaseMessaging.getInstance().subscribeToTopic(topic).await()
            println("Suscrito al topic: $topic")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun desuscribirDe(topic: String) {
        try {
            FirebaseMessaging.getInstance().unsubscribeFromTopic(topic).await()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}