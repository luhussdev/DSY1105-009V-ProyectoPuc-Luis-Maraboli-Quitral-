package com.example.proyectopuc_v10.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyectopuc_v10.ui.components.TarjetaProyecto
import com.example.proyectopuc_v10.ui.theme.AzulInstitucional
import com.example.proyectopuc_v10.ui.theme.Blanco
import com.example.proyectopuc_v10.viewmodel.ProyectoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(
    modifier: Modifier = Modifier,
    onVerDetalle: (Int) -> Unit = {},
    onVolver: () -> Unit = {}
) {
    val proyectoViewModel: ProyectoViewModel = viewModel()
    val proyectos by proyectoViewModel.proyectos.collectAsState()
    var mostrarDialogo by remember { mutableStateOf(false) }

    var titulo by remember { mutableStateOf("") }
    var areaTematica by remember { mutableStateOf("Construcción Industrializada") }
    var descripcion by remember { mutableStateOf("") }
    var investigador by remember { mutableStateOf("") }
    var institucion by remember { mutableStateOf("ANID / Fondef") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CIM UC - Noticias y Proyectos") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Blanco
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { proyectoViewModel.recargarDesdeServidor() }) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Sincronizar con servidor",
                            tint = Blanco
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulInstitucional,
                    titleContentColor = Blanco
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarDialogo = true },
                containerColor = AzulInstitucional,
                contentColor = Blanco
            ) {
                Icon(Icons.Default.Add, contentDescription = "Nuevo Proyecto I+D")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Proyectos y Capacidades I+D Destacadas",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(proyectos) { proyecto ->
                    TarjetaProyecto(
                        proyecto = proyecto,
                        onClick = { onVerDetalle(proyecto.id) },
                        onEliminar = { proyectoViewModel.eliminarProyecto(proyecto) }
                    )
                }
            }
        }

        if (mostrarDialogo) {
            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                title = { Text("Nuevo Proyecto I+D (Microservicio)") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = titulo,
                            onValueChange = { titulo = it },
                            label = { Text("Título del proyecto") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = areaTematica,
                            onValueChange = { areaTematica = it },
                            label = { Text("Área temática") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = descripcion,
                            onValueChange = { descripcion = it },
                            label = { Text("Descripción") }
                        )
                        OutlinedTextField(
                            value = investigador,
                            onValueChange = { investigador = it },
                            label = { Text("Investigador principal") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = institucion,
                            onValueChange = { institucion = it },
                            label = { Text("Institución financiadora") },
                            singleLine = true
                        )
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            if (titulo.isNotBlank() && investigador.isNotBlank()) {
                                proyectoViewModel.agregarProyecto(
                                    titulo = titulo,
                                    areaTematica = areaTematica,
                                    descripcion = descripcion,
                                    liderInvestigacion = investigador,
                                    institucionFinanciadora = institucion
                                )
                                titulo = ""
                                descripcion = ""
                                investigador = ""
                                mostrarDialogo = false
                            }
                        }
                    ) {
                        Text("Guardar en API")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarDialogo = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}