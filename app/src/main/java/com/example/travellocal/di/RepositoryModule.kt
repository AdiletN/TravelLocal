package com.example.travellocal.di

import com.example.travellocal.data.repository.AuthRepositoryImpl
import com.example.travellocal.data.repository.TripRepositoryImpl
import com.example.travellocal.domain.repository.AuthRepository
import com.example.travellocal.domain.repository.TripRepository
import com.example.travellocal.domain.repository.FavouriteRepository
import com.example.travellocal.domain.repository.FavouriteRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindTripRepository(
        tripRepositoryImpl: TripRepositoryImpl
    ): TripRepository

    @Binds
    @Singleton
    abstract fun bindFavouriteRepository(
        favouriteRepositoryImpl: FavouriteRepositoryImpl
    ): FavouriteRepository
}
