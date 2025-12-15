package com.example.travellocal.domain.model

data class Trip(
    val id: Int,
    val title: String,
    val location: String,
    val duration: String,
    val complexity: String,
    val rating: Double,
    val imageUrl: String
)