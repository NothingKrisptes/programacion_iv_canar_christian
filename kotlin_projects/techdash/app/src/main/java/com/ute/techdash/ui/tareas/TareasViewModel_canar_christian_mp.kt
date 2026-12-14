package com.ute.techdash.ui.tareas
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.data.db.AppDatabaseCanar
import com.ute.techdash.data.db.TareaEntityCanar
import com.ute.techdash.data.db.TareasRepositoryCanar
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TareasUiStateCanar(
    val tareas:     List<TareaEntityCanar> = emptyList(),
    val pendientes: Int               = 0,
    val busqueda:   String            = "",
    val filtro:     FiltroTareasCanar      = FiltroTareasCanar.TODAS
)

enum class FiltroTareasCanar { TODAS, PENDIENTES, COMPLETADAS }

class TareasViewModelCanar(
    private val repositorio: TareasRepositoryCanar
) : ViewModel() {

    private val _filtro   = MutableStateFlow(FiltroTareasCanar.TODAS)
    private val _busqueda = MutableStateFlow("")

    // Combinar filtro + búsqueda en un solo Flow de estado
    val uiState: StateFlow<TareasUiStateCanar> = combine(
        _filtro,
        _busqueda,
        repositorio.contadorPendientes
    ) { filtro, busqueda, pendientes ->
        Triple(filtro, busqueda, pendientes)
    }.flatMapLatest { (filtro, busqueda, pendientes) ->
        val flujoDatos = when {
            busqueda.isNotBlank() -> repositorio.buscar(busqueda)
            filtro == FiltroTareasCanar.PENDIENTES  ->
                repositorio.tareasPendientes
            filtro == FiltroTareasCanar.COMPLETADAS ->
                repositorio.todasLasTareas.map { it.filter { t -> t.completada } }
            else -> repositorio.todasLasTareas
        }
        flujoDatos.map { tareas ->
            TareasUiStateCanar(
                tareas     = tareas,
                pendientes = pendientes,
                busqueda   = busqueda,
                filtro     = filtro
            )
        }
    }.stateIn(
        scope            = viewModelScope,
        started          = SharingStarted.WhileSubscribed(5_000),
        initialValue     = TareasUiStateCanar()
    )

    fun setBusqueda(q: String)       { _busqueda.value = q }
    fun setFiltro(f: FiltroTareasCanar)   { _filtro.value   = f }

    fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1) {
        if (titulo.isBlank()) return
        viewModelScope.launch { repositorio.agregar(titulo, descripcion, prioridad) }
    }

    fun toggleCompletada(tarea: TareaEntityCanar) {
        viewModelScope.launch { repositorio.toggleCompletada(tarea) }
    }

    fun eliminar(tarea: TareaEntityCanar) {
        viewModelScope.launch { repositorio.eliminar(tarea) }
    }

    fun eliminarCompletadas() {
        viewModelScope.launch { repositorio.eliminarCompletadas() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val db = AppDatabaseCanar.getInstance(context)
                return TareasViewModelCanar(TareasRepositoryCanar(db.tareasDao())) as T
            }
        }
    }
}