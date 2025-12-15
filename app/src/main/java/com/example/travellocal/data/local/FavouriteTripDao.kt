package com.example.travellocal.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteTripDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavourite(trip: FavouriteTripEntity)

    @Query("DELETE FROM favourite_trips WHERE tripId = :tripId")
    suspend fun removeFavourite(tripId: Int)

    @Query("SELECT tripId FROM favourite_trips")
    fun getAllFavouriteIds(): Flow<List<Int>>

    @Query("SELECT EXISTS(SELECT 1 FROM favourite_trips WHERE tripId = :tripId)")
    fun isFavourite(tripId: Int): Flow<Boolean>
}
