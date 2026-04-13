package com.example.firstapp.data.repository

import com.example.firstapp.data.local.ResponsableDao
import com.example.firstapp.data.model.toDomain
import com.example.firstapp.data.model.toEntity
import com.example.firstapp.data.remote.RetrofitClient
import com.example.firstapp.domain.model.Responsable
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class ResponsableRepository(private val responsableDao: ResponsableDao) {

    fun getResponsables(): Flow<List<Responsable>> = responsableDao.getAllResponsables().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun fetchResponsablesDesdeKtor() {
        withContext(Dispatchers.IO) {
            try {
                val remotos = RetrofitClient.responsableApi.obtenerResponsables()
                remotos.forEach {
                    responsableDao.insertResponsable(it.toEntity())
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    suspend fun insertResponsable(responsable: Responsable) {
        withContext(Dispatchers.IO) {
            try {
                val confirmado = RetrofitClient.responsableApi.insertarResponsable(responsable)
                responsableDao.insertResponsable(confirmado.toEntity())
            } catch (e: Exception) {
                responsableDao.insertResponsable(responsable.toEntity())
                e.printStackTrace()
            }
        }
    }

    suspend fun deleteResponsable(responsable: Responsable) {
        withContext(Dispatchers.IO) {
            try {
                val idParaEliminar = responsable.id
                if (idParaEliminar != null && idParaEliminar != 0) {
                    RetrofitClient.responsableApi.eliminarResponsable(idParaEliminar)
                }
                responsableDao.deleteResponsable(responsable.toEntity())
            } catch (e: Exception) {
                responsableDao.deleteResponsable(responsable.toEntity())
                e.printStackTrace()
            }
        }
    }
}
