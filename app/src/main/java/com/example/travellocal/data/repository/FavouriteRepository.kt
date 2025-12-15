package com.example.travellocal.domain.repository

import com.example.travellocal.data.local.FavouriteTripDao
import com.example.travellocal.data.local.FavouriteTripEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface FavouriteRepository {
    suspend fun toggleFavouriteStatus(tripId: Int, isCurrentlyFavourite: Boolean)
    fun isFavourite(tripId: Int): Flow<Boolean>
    fun getFavouriteTripIds(): Flow<List<Int>>
}

class FavouriteRepositoryImpl @Inject constructor(
    private val favouriteTripDao: FavouriteTripDao
) : FavouriteRepository {

    override suspend fun toggleFavouriteStatus(tripId: Int, isCurrentlyFavourite: Boolean) {
        if (isCurrentlyFavourite) {
            favouriteTripDao.removeFavourite(tripId)
        } else {
            favouriteTripDao.addFavourite(FavouriteTripEntity(tripId = tripId))
        }
    }

    override fun isFavourite(tripId: Int): Flow<Boolean> {
        return favouriteTripDao.isFavourite(tripId)
    }

    override fun getFavouriteTripIds(): Flow<List<Int>> {
        return favouriteTripDao.getAllFavouriteIds()
    }
}
