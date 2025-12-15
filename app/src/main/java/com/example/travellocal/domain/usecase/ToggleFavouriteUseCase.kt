package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.repository.FavouriteRepository
import javax.inject.Inject

class ToggleFavouriteUseCase @Inject constructor(
    private val favouriteRepository: FavouriteRepository
) {
    suspend operator fun invoke(tripId: Int, isCurrentlyFavourite: Boolean) {
        favouriteRepository.toggleFavouriteStatus(tripId, isCurrentlyFavourite)
    }
}
