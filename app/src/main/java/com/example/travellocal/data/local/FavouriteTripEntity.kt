package com.example.travellocal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favourite_trips")
data class FavouriteTripEntity(
    @PrimaryKey
    val tripId: Int,
    val dateAdded: Long = System.currentTimeMillis()
)