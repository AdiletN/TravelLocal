package com.example.travellocal.data.database

import androidx.room.*
import com.example.travellocal.data.model.ProfileEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProfileDao {
    @Query("SELECT * FROM profile_data WHERE userId = :userId")
    fun getProfile(userId: Int): Flow<ProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: ProfileEntity)

    @Transaction
    suspend fun saveProfile(profile: ProfileEntity) {
        insertProfile(profile)
    }
}