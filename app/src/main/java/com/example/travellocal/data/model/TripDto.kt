package com.example.travellocal.data.model

import com.google.gson.annotations.SerializedName

data class TripDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("metr") val metr: String,
    @SerializedName("time") val time: String,
    @SerializedName("difficulty") val difficulty: String,
    @SerializedName("review") val review: Double,
    @SerializedName("main_photo") val mainPhoto: String
)