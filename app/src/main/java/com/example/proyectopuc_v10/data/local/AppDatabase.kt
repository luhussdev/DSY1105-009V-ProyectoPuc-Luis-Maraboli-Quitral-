package com.example.proyectopuc_v10.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

@Database(entities = [ProyectoEntity::class, UsuarioEntity::class], version = 11, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun proyectoDao(): ProyectoDao
    abstract fun UsuarioDao(): UsuarioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cim_uc_database"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .addCallback(AppDatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class AppDatabaseCallback : RoomDatabase.Callback() {
            override fun onOpen(db: SupportSQLiteDatabase) {
                super.onOpen(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        val dao = database.proyectoDao()
                        val proyectosExistentes = dao.obtenerTodosLosProyectos().firstOrNull()
                        if (proyectosExistentes.isNullOrEmpty()) {
                            precargarDatosIniciales(dao)
                        }
                    }
                }
            }
            suspend fun precargarDatosIniciales(dao: ProyectoDao) {
                val datosIniciales = listOf(
                    ProyectoEntity(
                        titulo = "Juan José Ugarte asume como rector de Duoc UC",
                        areaTematica = "Institucional y Liderazgo",
                        descripcion = "Tras liderar el CIM UC durante 16 años y presidir CORMA, el arquitecto y académico FADEU UC asume la rectoría de Duoc UC.",
                        liderInvestigacion = "Dr. Juan José Ugarte",
                        anio = 2026,
                        institucionFinanciadora = "CIM UC / Duoc UC"
                    )
                )
                datosIniciales.forEach { dao.insertarProyecto(it) }
            }
        }
    }
}