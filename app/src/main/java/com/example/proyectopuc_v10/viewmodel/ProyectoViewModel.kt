package com.example.proyectopuc_v10.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectopuc_v10.data.ProyectoRepository
import com.example.proyectopuc_v10.data.local.AppDatabase
import com.example.proyectopuc_v10.data.local.ProyectoEntity
import com.example.proyectopuc_v10.model.ProyectoCim
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProyectoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProyectoRepository

    val proyectos: StateFlow<List<ProyectoCim>>

    private val _sincronizando = MutableStateFlow(false)
    val sincronizando: StateFlow<Boolean> = _sincronizando.asStateFlow()

    init {
        val database = AppDatabase.obtenerBaseDatos(application)
        repository = ProyectoRepository(database.proyectoDao())

        proyectos = repository.todosLosProyectos
            .map { listaEntity ->
                listaEntity.map { entity ->
                    ProyectoCim(
                        id = entity.id,
                        titulo = entity.titulo,
                        areaTematica = entity.areaTematica,
                        descripcion = entity.descripcion,
                        liderInvestigacion = entity.liderInvestigacion,
                        anio = entity.anio,
                        institucionFinanciadora = entity.institucionFinanciadora
                    )
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )

        recargarDesdeServidor()
    }

    fun recargarDesdeServidor() {
        viewModelScope.launch {
            _sincronizando.value = true
            repository.sincronizarConMicroservicio()
            _sincronizando.value = false
        }
    }

    fun agregarProyecto(
        titulo: String,
        areaTematica: String,
        descripcion: String,
        liderInvestigacion: String,
        anio: Int = 2026,
        institucionFinanciadora: String = "ANID / CIM UC"
    ) {
        viewModelScope.launch {
            repository.agregarProyecto(
                titulo = titulo,
                areaTematica = areaTematica,
                descripcion = descripcion,
                liderInvestigacion = liderInvestigacion,
                anio = anio,
                institucionFinanciadora = institucionFinanciadora
            )
        }
    }

    fun eliminarProyecto(proyecto: ProyectoCim) {
        viewModelScope.launch {
            repository.eliminarProyecto(
                ProyectoEntity(
                    id = proyecto.id,
                    titulo = proyecto.titulo,
                    areaTematica = proyecto.areaTematica,
                    descripcion = proyecto.descripcion,
                    liderInvestigacion = proyecto.liderInvestigacion,
                    anio = proyecto.anio,
                    institucionFinanciadora = proyecto.institucionFinanciadora
                )
            )
        }
    }
}