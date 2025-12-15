package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.repository.TripRepository
import javax.inject.Inject

class GetTripsUseCase @Inject constructor(
    private val repository: TripRepository
) {
    suspend operator fun invoke(): Result<List<Trip>> {
        return repository.getTrips()
    }
}