package com.example.travellocal.domain.model

data class TripDetails(
    val id: Int,
    val title: String,
    val description: String,
    val altitude: String,
    val duration: String,
    val complexity: String,
    val rating: Double,
    val price: String,
    val photoUrls: List<String>,
    val gpsFileUrl: String?
)