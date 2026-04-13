package com.example.firstapp.viewModel

import androidx.compose.runtime.*
import androidx.lifecycle.*
import com.example.firstapp.domain.model.Tarea
import com.example.firstapp.domain.model.Responsable
import com.example.firstapp.data.repository.TareaRepository
import com.example.firstapp.data.repository.ResponsableRepository
import com.example.firstapp.ui.states.MainUiState
import kotlinx.coroutines.launch

class MainViewModel(
    private val tareaRepository: TareaRepository,
    private val responsableRepository: ResponsableRepository
) : ViewModel() {

    var uiState by mutableStateOf(MainUiState())
        private set

    // Propiedad computada para filtrar las tareas según la búsqueda
    val tareasFiltradas: List<Tarea>
        get() {
            val query = uiState.searchQuery.lowercase().trim()
            return if (query.isEmpty()) {
                uiState.tareas
            } else {
                uiState.tareas.filter { 
                    it.nombre.lowercase().contains(query) || 
                    it.responsable.lowercase().contains(query)
                }
            }
        }

    init {
        // Observar Tareas
        viewModelScope.launch {
            tareaRepository.getTareas().collect { lista ->
                uiState = uiState.copy(tareas = lista)
            }
        }
        // Observar Responsables
        viewModelScope.launch {
            responsableRepository.getResponsables().collect { lista ->
                uiState = uiState.copy(responsables = lista)
            }
        }
        sincronizarConNube()
    }

    fun sincronizarConNube() {
        viewModelScope.launch { 
            tareaRepository.fetchTareasDesdeKtor() 
            responsableRepository.fetchResponsablesDesdeKtor()
        }
    }

    fun setMostrarTareas(mostrar: Boolean) {
        uiState = uiState.copy(mostrarTareas = mostrar)
    }

    // --- LÓGICA DE BÚSQUEDA ---
    fun onSearchQueryChange(newQuery: String) {
        uiState = uiState.copy(searchQuery = newQuery)
    }

    // --- LÓGICA DE TAREAS ---
    fun onDescripcionChange(nuevaDesc: String) { uiState = uiState.copy(description = nuevaDesc) }
    
    fun onResponsableChange(nombre: String, id: Int) { 
        uiState = uiState.copy(responsable = nombre, responsableId = id) 
    }
    
    fun marcador(nuevoValor: Boolean) { uiState = uiState.copy(marca = nuevoValor) }

    fun seleccionarParaEditar(tarea: Tarea) {
        uiState = uiState.copy(
            editarTarea = tarea,
            description = tarea.nombre,
            responsable = tarea.responsable,
            responsableId = tarea.responsableId,
            marca = tarea.esCompletada
        )
    }

    fun actualizarTareaRepo() {
        val tareaOriginal = uiState.editarTarea ?: return
        viewModelScope.launch {
            val tareaEditada = tareaOriginal.copy(
                nombre = uiState.description,
                responsable = uiState.responsable,
                responsableId = uiState.responsableId,
                esCompletada = uiState.marca
            )
            tareaRepository.updateTarea(tareaEditada)
            cancelarEdicion()
            sincronizarConNube()
        }
    }

    fun agregarTarea() {
        if (uiState.description.isNotBlank()) {
            viewModelScope.launch {
                tareaRepository.insertTarea(
                    Tarea(
                        nombre = uiState.description,
                        responsable = uiState.responsable,
                        responsableId = uiState.responsableId,
                        esCompletada = uiState.marca
                    )
                )
                cancelarEdicion()
                sincronizarConNube()
            }
        }
    }

    fun eliminarTarea(tarea: Tarea) {
        viewModelScope.launch { 
            tareaRepository.deleteTarea(tarea)
            sincronizarConNube()
        }
    }

    fun toggleTarea(tarea: Tarea) {
        viewModelScope.launch { 
            tareaRepository.updateTarea(tarea.copy(esCompletada = !tarea.esCompletada))
            sincronizarConNube()
        }
    }

    fun cancelarEdicion() {
        uiState = uiState.copy(
            editarTarea = null, 
            description = "", 
            responsable = "", 
            responsableId = null, 
            marca = false
        )
    }

    // --- LÓGICA DE RESPONSABLES ---
    fun onNombreResponsableChange(v: String) { uiState = uiState.copy(nombreResponsable = v) }
    fun onApellidoPaternoChange(v: String) { uiState = uiState.copy(apellidoPaterno = v) }
    fun onApellidoMaternoChange(v: String) { uiState = uiState.copy(apellidoMaterno = v) }
    fun onEdadChange(v: String) { uiState = uiState.copy(edad = v) }
    fun onTelefonoChange(v: String) { uiState = uiState.copy(telefono = v) }
    fun onEmailChange(v: String) { uiState = uiState.copy(email = v) }

    fun agregarResponsable() {
        if (uiState.nombreResponsable.isNotBlank()) {
            viewModelScope.launch {
                val r = Responsable(
                    nombre = uiState.nombreResponsable,
                    apellido_paterno = uiState.apellidoPaterno,
                    apellido_materno = uiState.apellidoMaterno,
                    edad = uiState.edad.toIntOrNull() ?: 0,
                    telefono = uiState.telefono,
                    email = uiState.email
                )
                responsableRepository.insertResponsable(r)
                limpiarFormularioResponsable()
                sincronizarConNube()
            }
        }
    }

    private fun limpiarFormularioResponsable() {
        uiState = uiState.copy(
            nombreResponsable = "",
            apellidoPaterno = "",
            apellidoMaterno = "",
            edad = "",
            telefono = "",
            email = ""
        )
    }

    fun eliminarResponsable(responsable: Responsable) {
        viewModelScope.launch {
            responsableRepository.deleteResponsable(responsable)
            sincronizarConNube()
        }
    }
}
