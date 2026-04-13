package com.example.firstapp.data.remote

import com.example.firstapp.domain.model.Tarea
import retrofit2.Response
import retrofit2.http.*

interface TareaApiService {

    @GET("tareas")
    suspend fun obtenerTareas(): List<Tarea>

    @POST("tareas")
    suspend fun insertarTarea(@Body tarea: Tarea): Tarea

    // El {id} en la URL debe coincidir con el @Path("id")
    @PUT("tareas/{id}")
    suspend fun actualizarTarea(
        @Path("id") id: Int,
        @Body tarea: Tarea
    ): Response<Unit>

    @DELETE("tareas/{id}")
    suspend fun eliminarTarea(
        @Path("id") id: Int
    ): Response<Unit>
}