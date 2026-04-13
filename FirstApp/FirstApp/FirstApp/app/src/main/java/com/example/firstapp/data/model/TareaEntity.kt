package com.example.firstapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.firstapp.domain.model.Tarea
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "tareas")
data class TareaEntity(
    @PrimaryKey(autoGenerate = true) 
    val id: Int? = null, 
    val nombre: String,
    @SerialName("es_completada")
    val esCompletada: Boolean = false,
    @SerialName("responsable_id")
    val responsableId: Int? = null,
    val responsable: String = ""
)

fun TareaEntity.toDomain() = Tarea(
    id = id ?: 0,
    nombre = nombre,
    esCompletada = esCompletada,
    responsableId = responsableId,
    responsable = responsable
)

fun Tarea.toEntity() = TareaEntity(
    id = if (id == 0) null else id,
    nombre = nombre,
    esCompletada = esCompletada,
    responsableId = responsableId,
    responsable = responsable
)
