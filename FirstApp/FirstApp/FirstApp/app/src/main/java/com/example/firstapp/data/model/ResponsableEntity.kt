package com.example.firstapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.firstapp.domain.model.Responsable

@Entity(tableName = "responsables")
data class ResponsableEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val nombre: String,
    val apellido_paterno: String,
    val apellido_materno: String,
    val edad: Int,
    val telefono: String,
    val email: String
)

fun ResponsableEntity.toDomain() = Responsable(
    id = id,
    nombre = nombre,
    apellido_paterno = apellido_paterno,
    apellido_materno = apellido_materno,
    edad = edad,
    telefono = telefono,
    email = email
)

fun Responsable.toEntity() = ResponsableEntity(
    id = id,
    nombre = nombre,
    apellido_paterno = apellido_paterno,
    apellido_materno = apellido_materno,
    edad = edad,
    telefono = telefono,
    email = email
)
