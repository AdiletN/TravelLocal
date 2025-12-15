package com.example.travellocal.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [FavouriteTripEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favouriteTripDao(): FavouriteTripDao
}