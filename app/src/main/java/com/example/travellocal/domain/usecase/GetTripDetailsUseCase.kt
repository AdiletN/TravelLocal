package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.model.TripDetails
import com.example.travellocal.domain.repository.TripRepository
import javax.inject.Inject

class GetTripDetailsUseCase @Inject constructor(
    private val repository: TripRepository
) {
    suspend operator fun invoke(tripId: Int): Result<TripDetails> {
        return repository.getTripDetails(tripId)
    }
}