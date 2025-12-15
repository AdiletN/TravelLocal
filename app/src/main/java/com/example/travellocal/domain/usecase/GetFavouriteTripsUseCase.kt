package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.repository.FavouriteRepository
import com.example.travellocal.domain.repository.TripRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetFavouriteTripsUseCase @Inject constructor(
    private val favouriteRepository: FavouriteRepository,
    private val tripRepository: TripRepository
) {
    operator fun invoke(): Flow<Result<List<Trip>>> = flow {
        favouriteRepository.getFavouriteTripIds()
            .collect { favouriteIds ->
                if (favouriteIds.isEmpty()) {
                    emit(Result.success(emptyList()))
                    return@collect
                }

                val results = favouriteIds.map { id ->
                    tripRepository.getTrip(id)
                }

                val successfulTrips = results.mapNotNull { it.getOrNull() }
                emit(Result.success(successfulTrips))
            }
    }
}
