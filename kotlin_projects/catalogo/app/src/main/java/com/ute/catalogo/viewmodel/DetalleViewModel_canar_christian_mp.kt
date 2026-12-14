package com.ute.catalogo.viewmodel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ute.catalogo.model.Mascota
import com.ute.catalogo.model.mascotasDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleViewModel(
    // SavedStateHandle: mapa persistente que Navigation llena con los
    // argumentos de la ruta. Sobrevive a rotaciones y process death.
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    // checkNotNull lanza excepción si el argumento no existe en la ruta
    // — falla rápido en lugar de comportamiento impredecible
    private val mascotaId: Int = checkNotNull(savedStateHandle["id"])

    private val _uiState = MutableStateFlow<UiState<Mascota>>(UiState.Loading)
    val uiState: StateFlow<UiState<Mascota>> = _uiState.asStateFlow()

    init { cargarDetalle() }

    private fun cargarDetalle() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            delay(400) // simula latencia
            val mascota = mascotasDeMuestra.find { it.id == mascotaId }
            _uiState.value = if (mascota != null) {
                UiState.Success(mascota)
            } else {
                UiState.Error("Mascota #$mascotaId no encontrada")
            }
        }
    }
}