package com.ute.techdash.data.db
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities  = [TareaEntityCanar::class, EtiquetaEntityCanar::class],
    version   = 1,
    exportSchema = false
)
abstract class AppDatabaseCanar : RoomDatabase() {
    abstract fun tareasDao(): TareasDaoCanar

    companion object {
        @Volatile
        private var INSTANCE: AppDatabaseCanar? = null

        fun getInstance(context: Context): AppDatabaseCanar {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabaseCanar::class.java,
                    "app_database_canar"
                )
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Datos iniciales (seed): sin datos semilla; las etiquetas (Salud, Alimentación, Paseo, Adopción)
                            // y las tareas de cuidado de las mascotas se crean desde la app
                        }
                    })
                    // Manejo de migraciones
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
                db
            }
        }
    }
}