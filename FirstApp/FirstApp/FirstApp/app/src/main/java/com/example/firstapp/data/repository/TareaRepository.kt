package com.example.firstapp.data.repository

import android.util.Log
import com.example.firstapp.data.local.TareaDao
import com.example.firstapp.data.model.toDomain
import com.example.firstapp.data.model.toEntity
import com.example.firstapp.data.remote.RetrofitClient
import com.example.firstapp.domain.model.Tarea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class TareaRepository(private val tareaDao: TareaDao) {

    fun getTareas(): Flow<List<Tarea>> = tareaDao.getAllTareas().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun fetchTareasDesdeKtor() {
        withContext(Dispatchers.IO) {
            try {
                val tareasRemotas = RetrofitClient.tareaApi.obtenerTareas()
                tareasRemotas.forEach { tarea ->
                    tareaDao.insertTarea(tarea.toEntity())
                }
            } catch (e: Exception) {
                Log.e("TAREA_REPO", "Error fetch: ${e.message}")
            }
        }
    }

    suspend fun insertTarea(tarea: Tarea) {
        withContext(Dispatchers.IO) {
            try {
                val tareaConfirmada = RetrofitClient.tareaApi.insertarTarea(tarea)
                tareaDao.insertTarea(tareaConfirmada.toEntity())
            } catch (e: Exception) {
                // Si falla el servidor (ej: Ktor apagado), guardamos en local para que aparezca
                tareaDao.insertTarea(tarea.toEntity())
                Log.e("TAREA_REPO", "Error insert: ${e.message}")
            }
        }
    }

    suspend fun updateTarea(tarea: Tarea) {
        withContext(Dispatchers.IO) {
            try {
                if (tarea.id != null && tarea.id > 0) {
                    RetrofitClient.tareaApi.actualizarTarea(tarea.id, tarea)
                }
                tareaDao.updateTarea(tarea.toEntity())
            } catch (e: Exception) {
                tareaDao.updateTarea(tarea.toEntity())
                Log.e("TAREA_REPO", "Error update: ${e.message}")
            }
        }
    }

    suspend fun deleteTarea(tarea: Tarea) {
        withContext(Dispatchers.IO) {
            try {
                if (tarea.id != null && tarea.id > 0) {
                    RetrofitClient.tareaApi.eliminarTarea(tarea.id)
                }
                tareaDao.deleteTarea(tarea.toEntity())
            } catch (e: Exception) {
                tareaDao.deleteTarea(tarea.toEntity())
                Log.e("TAREA_REPO", "Error delete: ${e.message}")
            }
        }
    }
}
