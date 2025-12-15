package com.example.travellocal.domain.repository

import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.model.TripDetails

interface TripRepository {
    suspend fun getTrips(): Result<List<Trip>>
    suspend fun getTripDetails(tripId: Int): Result<TripDetails>
    suspend fun getTrip(id: Int): Result<Trip>
}