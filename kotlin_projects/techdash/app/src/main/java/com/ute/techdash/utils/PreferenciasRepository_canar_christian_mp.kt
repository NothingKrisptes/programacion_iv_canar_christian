package com.ute.techdash.utils
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

// Extensión de Context — crea una sola instancia del DataStore
val Context.dataStoreCanar: DataStore<Preferences> by preferencesDataStore(name = "preferencias_app_canar")

// Claves tipadas para cada preferencia del adoptante
object PreferenciasKeysCanar {
    val MODO_OSCURO      = booleanPreferencesKey("modo_oscuro")
    val NOMBRE_USUARIO   = stringPreferencesKey("nombre_usuario")
    val TAMANO_FUENTE    = intPreferencesKey("tamano_fuente")
    val PRIMERA_VEZ      = booleanPreferencesKey("primera_vez")
    val TOKEN_SESION     = stringPreferencesKey("token_sesion")
    val ULTIMA_BUSQUEDA  = stringPreferencesKey("ultima_busqueda")
}

class PreferenciasRepositoryCanar(private val context: Context) {

    // ── Lectura ──────────────────────────────────────────────────────

    val modoOscuro: Flow<Boolean> = context.dataStoreCanar.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeysCanar.MODO_OSCURO] ?: false }

    val nombreUsuario: Flow<String> = context.dataStoreCanar.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeysCanar.NOMBRE_USUARIO] ?: "" }

    val tamanioFuente: Flow<Int> = context.dataStoreCanar.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeysCanar.TAMANO_FUENTE] ?: 16 }

    val esPrimeraVez: Flow<Boolean> = context.dataStoreCanar.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeysCanar.PRIMERA_VEZ] ?: true }

    val tokenSesion: Flow<String?> = context.dataStoreCanar.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeysCanar.TOKEN_SESION] }

    // ── Escritura ────────────────────────────────────────────────────

    suspend fun setModoOscuro(activo: Boolean) {
        context.dataStoreCanar.edit { prefs ->
            prefs[PreferenciasKeysCanar.MODO_OSCURO] = activo
        }
    }

    suspend fun setNombreUsuario(nombre: String) {
        context.dataStoreCanar.edit { prefs ->
            prefs[PreferenciasKeysCanar.NOMBRE_USUARIO] = nombre
        }
    }

    suspend fun setTamanioFuente(tamano: Int) {
        context.dataStoreCanar.edit { prefs ->
            prefs[PreferenciasKeysCanar.TAMANO_FUENTE] = tamano.coerceIn(12, 24)
        }
    }

    suspend fun marcarPrimeraVezCompletada() {
        context.dataStoreCanar.edit { prefs ->
            prefs[PreferenciasKeysCanar.PRIMERA_VEZ] = false
        }
    }

    suspend fun guardarToken(token: String) {
        context.dataStoreCanar.edit { prefs ->
            prefs[PreferenciasKeysCanar.TOKEN_SESION] = token
        }
    }

    suspend fun cerrarSesion() {
        context.dataStoreCanar.edit { prefs ->
            prefs.remove(PreferenciasKeysCanar.TOKEN_SESION)
            prefs.remove(PreferenciasKeysCanar.NOMBRE_USUARIO)
        }
    }

    // Limpiar todas las preferencias
    suspend fun limpiarTodo() {
        context.dataStoreCanar.edit { it.clear() }
    }
}