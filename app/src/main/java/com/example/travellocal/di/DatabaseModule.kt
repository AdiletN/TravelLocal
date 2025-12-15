package com.example.travellocal.di

import android.content.Context
import androidx.room.Room
import com.example.travellocal.data.database.TravelLocalDatabase
import com.example.travellocal.data.database.UserDao
import com.example.travellocal.data.database.ProfileDao
import com.example.travellocal.data.local.FavouriteTripDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TravelLocalDatabase {
        return Room.databaseBuilder(
            context,
            TravelLocalDatabase::class.java,
            "travel_local_db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: TravelLocalDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideFavouriteTripDao(database: TravelLocalDatabase): FavouriteTripDao {
        return database.favouriteTripDao()
    }

    @Provides
    @Singleton
    fun provideProfileDao(database: TravelLocalDatabase): ProfileDao {
        return database.profileDao()
    }
}
