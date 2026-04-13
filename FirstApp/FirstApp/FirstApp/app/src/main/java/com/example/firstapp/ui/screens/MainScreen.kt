@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.firstapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.viewModel.MainViewModel
import com.example.firstapp.domain.model.Tarea
import com.example.firstapp.domain.model.Responsable

@Composable
fun MainScreen(viewModel: MainViewModel) {
    val state = viewModel.uiState

    LaunchedEffect(Unit) {
        viewModel.sincronizarConNube()
    }

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = { Text("Gestión de Tareas y Responsables") }
                )
                TabRow(selectedTabIndex = if (state.mostrarTareas) 0 else 1) {
                    Tab(
                        selected = state.mostrarTareas,
                        onClick = { viewModel.setMostrarTareas(true) },
                        text = { Text("Tareas") }
                    )
                    Tab(
                        selected = !state.mostrarTareas,
                        onClick = { viewModel.setMostrarTareas(false) },
                        text = { Text("Responsables") }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            if (state.mostrarTareas) {
                TareasView(viewModel)
            } else {
                ResponsablesView(viewModel)
            }
        }
    }
}

@Composable
fun TareasView(viewModel: MainViewModel) {
    val state = viewModel.uiState
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // --- BUSCADOR ---
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { viewModel.onSearchQueryChange(it) },
            label = { Text("🔍 Buscar tarea o responsable...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        // --- FORMULARIO ---
        Text("Nueva Tarea", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        TextField(
            value = state.description,
            onValueChange = { viewModel.onDescripcionChange(it) },
            label = { Text("Nombre de la tarea") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = state.responsable,
                onValueChange = { },
                label = { Text("Asignar Responsable") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { expanded = true }) {
                        Text("▼")
                    }
                }
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth(0.9f)
            ) {
                state.responsables.forEach { resp ->
                    DropdownMenuItem(
                        text = { Text("${resp.nombre} ${resp.apellido_paterno}") },
                        onClick = {
                            viewModel.onResponsableChange(resp.nombre, resp.id ?: 0)
                            expanded = false
                        }
                    )
                }
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = state.marca, onCheckedChange = { viewModel.marcador(it) })
            Text("¿Está completada?")
        }

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                if (state.description.isNotBlank()) {
                    if (state.editarTarea != null) viewModel.actualizarTareaRepo()
                    else viewModel.agregarTarea()
                }
            }
        ) {
            Text(if (state.editarTarea != null) "GUARDAR CAMBIOS" else "AGREGAR TAREA")
        }

        if (state.editarTarea != null) {
            TextButton(onClick = { viewModel.cancelarEdicion() }, modifier = Modifier.fillMaxWidth()) {
                Text("Cancelar Edición", color = Color.Red)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Lista de Tareas:", fontWeight = FontWeight.Bold)

        // CAMBIO: Usamos tareasFiltradas en lugar de state.tareas
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(viewModel.tareasFiltradas) { tarea -> TareaItem(tarea, viewModel) }
        }
    }
}

@Composable
fun ResponsablesView(viewModel: MainViewModel) {
    val state = viewModel.uiState

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        item {
            Text("Nuevo Responsable", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            
            TextField(value = state.nombreResponsable, onValueChange = { viewModel.onNombreResponsableChange(it) }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(4.dp))
            TextField(value = state.apellidoPaterno, onValueChange = { viewModel.onApellidoPaternoChange(it) }, label = { Text("Apellido Paterno") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(4.dp))
            TextField(value = state.apellidoMaterno, onValueChange = { viewModel.onApellidoMaternoChange(it) }, label = { Text("Apellido Materno") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(4.dp))
            TextField(value = state.edad, onValueChange = { viewModel.onEdadChange(it) }, label = { Text("Edad") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            Spacer(modifier = Modifier.height(4.dp))
            TextField(value = state.telefono, onValueChange = { viewModel.onTelefonoChange(it) }, label = { Text("Teléfono") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
            Spacer(modifier = Modifier.height(4.dp))
            TextField(value = state.email, onValueChange = { viewModel.onEmailChange(it) }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
            
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = { viewModel.agregarResponsable() }, modifier = Modifier.fillMaxWidth()) {
                Text("Añadir Responsable")
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            Text("Responsables Registrados:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
        }

        items(state.responsables) { resp ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${resp.nombre} ${resp.apellido_paterno}", fontWeight = FontWeight.Bold)
                        Text("Email: ${resp.email}", fontSize = 12.sp, color = Color.Gray)
                        Text("Tel: ${resp.telefono}", fontSize = 12.sp, color = Color.Gray)
                        val tareasAsignadas = state.tareas.count { it.responsable == resp.nombre }
                        Text("Tareas: $tareasAsignadas", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                    }
                    IconButton(onClick = { viewModel.eliminarResponsable(resp) }) { Text("❌") }
                }
            }
        }
    }
}

@Composable
fun TareaItem(tarea: Tarea, viewModel: MainViewModel) {
    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { viewModel.toggleTarea(tarea) }) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(tarea.nombre, fontWeight = FontWeight.SemiBold)
                Text("Resp: ${tarea.responsable}", fontSize = 12.sp, color = Color.Gray)
            }
            Text(if (tarea.esCompletada) "🟢" else "🟠")
            IconButton(onClick = { viewModel.seleccionarParaEditar(tarea) }) { Text("✍️") }
            IconButton(onClick = { viewModel.eliminarTarea(tarea) }) { Text("🔥") }
        }
    }
}
