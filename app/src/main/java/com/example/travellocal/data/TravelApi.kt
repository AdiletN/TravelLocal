package com.example.travellocal.data

import com.example.travellocal.data.model.TripDto
import com.example.travellocal.data.model.TripDetailsDto
import retrofit2.http.GET
import retrofit2.http.Path
interface TravelApi {
    @GET("trips")
    suspend fun getTrips(): List<TripDto>
    @GET("info/{tripId}")
    suspend fun getTripDetails(@Path("tripId") tripId: Int): TripDetailsDto
}