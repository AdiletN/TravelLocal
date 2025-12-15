package com.example.travellocal.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.travellocal.data.local.FavouriteTripDao
import com.example.travellocal.data.local.FavouriteTripEntity
import com.example.travellocal.data.model.ProfileEntity
import com.example.travellocal.data.model.UserEntity

@Database(
    entities = [UserEntity::class, FavouriteTripEntity::class, ProfileEntity::class],
    version = 3,
    exportSchema = false
)
abstract class TravelLocalDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun favouriteTripDao(): FavouriteTripDao
    abstract fun profileDao(): ProfileDao
}