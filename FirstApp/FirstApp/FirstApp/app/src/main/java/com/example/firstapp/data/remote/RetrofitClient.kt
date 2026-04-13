package com.example.firstapp.data.remote

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8080/"

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val tareaApi: TareaApiService by lazy {
        retrofit.create(TareaApiService::class.java)
    }

    val responsableApi: ResponsableApiService by lazy {
        retrofit.create(ResponsableApiService::class.java)
    }

    // Mantener 'instancia' para compatibilidad con código antiguo de TareaRepository
    val instancia: TareaApiService get() = tareaApi
}
