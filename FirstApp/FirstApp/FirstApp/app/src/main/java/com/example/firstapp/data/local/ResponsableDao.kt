package com.example.firstapp.data.local

import androidx.room.*
import com.example.firstapp.data.model.ResponsableEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ResponsableDao {
    @Query("SELECT * FROM responsables")
    fun getAllResponsables(): Flow<List<ResponsableEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResponsable(responsable: ResponsableEntity)

    @Update
    suspend fun updateResponsable(responsable: ResponsableEntity)

    @Delete
    suspend fun deleteResponsable(responsable: ResponsableEntity)
}
