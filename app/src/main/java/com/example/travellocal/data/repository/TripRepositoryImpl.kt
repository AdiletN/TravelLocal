package com.example.travellocal.data.repository

import com.example.travellocal.data.TravelApi
import com.example.travellocal.data.model.toDomain
import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.repository.TripRepository
import com.example.travellocal.data.model.toDomain as toDetailsDomain
import com.example.travellocal.domain.model.TripDetails
import javax.inject.Inject

class TripRepositoryImpl @Inject constructor(
    private val api: TravelApi
) : TripRepository {

    override suspend fun getTrips(): Result<List<Trip>> {
        return try {
            val tripDtos = api.getTrips()
            Result.success(tripDtos.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTrip(id: Int): Result<Trip> {
        return try {
            val allTripsDto = api.getTrips()
            val targetTripDto = allTripsDto.firstOrNull { it.id == id }
            if (targetTripDto != null) Result.success(targetTripDto.toDomain())
            else Result.failure(NoSuchElementException("Trip with ID $id not found."))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getTripDetails(tripId: Int): Result<TripDetails> {
        return try {
            val detailsDto = api.getTripDetails(tripId)
            Result.success(detailsDto.toDetailsDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
