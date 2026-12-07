package com.ute.catalogo.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Mascota
import com.ute.catalogo.model.mascotasDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MascotasViewModel : ViewModel() {

    // Estado privado mutable — solo el ViewModel lo modifica
    private val _mascotas = MutableStateFlow<List<Mascota>>(emptyList())
    // Estado público de solo lectura — la UI lo observa
    val mascotas: StateFlow<List<Mascota>> = _mascotas.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    // Lista completa en memoria — la fuente de verdad local
    private var todosLosMascotas: List<Mascota> = emptyList()

    // init se ejecuta cuando el ViewModel se crea por primera vez
    init {
        cargarMascotas()
    }

    private fun cargarMascotas() {
        // viewModelScope.launch: coroutine segura atada al ViewModel
        viewModelScope.launch {
            _cargando.value = true
            delay(800) // simula latencia de red — en Paso 5 será una llamada real
            todosLosMascotas = mascotasDeMuestra
            _mascotas.value = todosLosMascotas
            _cargando.value = false
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        // Filtra la lista local sin llamar a la red
        _mascotas.value = if (query.isBlank()) {
            todosLosMascotas
        } else {
            todosLosMascotas.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                        it.especie.contains(query, ignoreCase = true)
            }
        }
    }

    fun recargar() { cargarMascotas() }
}