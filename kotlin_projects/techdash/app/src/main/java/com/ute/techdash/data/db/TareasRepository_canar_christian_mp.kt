package com.ute.techdash.data.db
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TareasRepositoryCanar(private val dao: TareasDaoCanar) {

    // Flows públicos
    val todasLasTareas: Flow<List<TareaEntityCanar>>  = dao.obtenerTodas()
    val tareasPendientes: Flow<List<TareaEntityCanar>> = dao.obtenerPorEstado(false)
    val contadorPendientes: Flow<Int>             = dao.contarPendientes()

    fun buscar(query: String): Flow<List<TareaEntityCanar>> = dao.buscar(query)

    // Operaciones suspendidas
    suspend fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1): Long =
        dao.insertar(TareaEntityCanar(titulo = titulo, descripcion = descripcion, prioridad = prioridad))

    suspend fun toggleCompletada(tarea: TareaEntityCanar) =
        dao.toggleCompletada(tarea.id, !tarea.completada)

    suspend fun actualizar(tarea: TareaEntityCanar) = dao.actualizar(tarea)

    suspend fun eliminar(tarea: TareaEntityCanar) = dao.eliminar(tarea)

    suspend fun eliminarCompletadas() = dao.eliminarCompletadas()
}