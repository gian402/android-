package com.example.firstapp.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
data class Tarea(
    val id: Int? = 0,
    val nombre: String,
    @SerialName("responsable_id")
    val responsableId: Int? = null,
    val responsable: String = "",

    @SerialName("es_completada")
    val esCompletada: Boolean = false,

    @Transient
    val editarTarea: Tarea? = null
)
