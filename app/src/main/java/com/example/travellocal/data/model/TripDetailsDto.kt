package com.example.travellocal.data.model

import com.google.gson.annotations.SerializedName

data class TripDetailsDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("info") val info: String,
    @SerializedName("metr") val metr: String,
    @SerializedName("time") val time: String,
    @SerializedName("difficulty") val difficulty: String,
    @SerializedName("review") val review: Double,
    @SerializedName("price") val price: String,
    @SerializedName("photos") val photos: List<String>,
    @SerializedName("Gps") val gpsUrl: String?
)