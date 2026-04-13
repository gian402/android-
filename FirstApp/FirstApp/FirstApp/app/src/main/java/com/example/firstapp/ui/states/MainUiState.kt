package com.example.firstapp.ui.states

import com.example.firstapp.domain.model.Tarea
import com.example.firstapp.domain.model.Responsable

data class MainUiState(
    val tareas: List<Tarea> = emptyList(),
    val responsables: List<Responsable> = emptyList(),
    
    // Para Tareas
    val description: String = "",
    val marca: Boolean = false,
    val responsable: String = "",
    val responsableId: Int? = null,
    val editarTarea: Tarea? = null,
    val searchQuery: String = "", // Campo para búsqueda
    
    // Para Responsables
    val nombreResponsable: String = "",
    val apellidoPaterno: String = "",
    val apellidoMaterno: String = "",
    val edad: String = "",
    val telefono: String = "",
    val email: String = "",
    val editarResponsable: Responsable? = null,
    
    // Navegación simple
    val mostrarTareas: Boolean = true
)
