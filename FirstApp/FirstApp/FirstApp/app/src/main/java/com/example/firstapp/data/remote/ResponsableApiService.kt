package com.example.firstapp.data.remote

import com.example.firstapp.domain.model.Responsable
import retrofit2.Response
import retrofit2.http.*

interface ResponsableApiService {
    @GET("responsables")
    suspend fun obtenerResponsables(): List<Responsable>

    @POST("responsables")
    suspend fun insertarResponsable(@Body responsable: Responsable): Responsable

    @PUT("responsables/{id}")
    suspend fun actualizarResponsable(@Path("id") id: Int, @Body responsable: Responsable): Response<Unit>

    @DELETE("responsables/{id}")
    suspend fun eliminarResponsable(@Path("id") id: Int): Response<Unit>
}
