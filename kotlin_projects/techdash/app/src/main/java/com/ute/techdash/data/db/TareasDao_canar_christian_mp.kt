package com.ute.techdash.data.db
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TareasDaoCanar {

    // Flow — la UI se actualiza sola cuando cambian las tareas de cuidado
    @Query("SELECT * FROM tareas ORDER BY prioridad DESC, creadaEn DESC")
    fun obtenerTodas(): Flow<List<TareaEntityCanar>>

    @Query("SELECT * FROM tareas WHERE completada = :completada ORDER BY prioridad DESC")
    fun obtenerPorEstado(completada: Boolean): Flow<List<TareaEntityCanar>>

    @Query("SELECT * FROM tareas WHERE titulo LIKE '%' || :busqueda || '%'")
    fun buscar(busqueda: String): Flow<List<TareaEntityCanar>>

    @Query("SELECT COUNT(*) FROM tareas WHERE completada = 0")
    fun contarPendientes(): Flow<Int>

    // Suspend — operación puntual
    @Query("SELECT * FROM tareas WHERE id = :id")
    suspend fun obtenerPorId(id: Int): TareaEntityCanar?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(tarea: TareaEntityCanar): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(tareas: List<TareaEntityCanar>)

    @Update
    suspend fun actualizar(tarea: TareaEntityCanar)

    @Query("UPDATE tareas SET completada = :completada WHERE id = :id")
    suspend fun toggleCompletada(id: Int, completada: Boolean)

    @Delete
    suspend fun eliminar(tarea: TareaEntityCanar)

    @Query("DELETE FROM tareas WHERE completada = 1")
    suspend fun eliminarCompletadas()

    @Query("DELETE FROM tareas")
    suspend fun eliminarTodas()
}