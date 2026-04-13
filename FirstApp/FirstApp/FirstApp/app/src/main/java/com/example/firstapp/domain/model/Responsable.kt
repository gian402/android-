package com.example.firstapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class Responsable(
    val id: Int? = null,
    val nombre: String,
    val apellido_paterno: String = "",
    val apellido_materno: String = "",
    val edad: Int = 0,
    val telefono: String = "",
    val email: String = ""
)
