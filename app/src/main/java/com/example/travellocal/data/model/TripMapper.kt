package com.example.travellocal.data.model

import com.example.travellocal.domain.model.Trip

fun TripDto.toDomain(): Trip {
    return Trip(
        id = id,
        title = name,
        location = metr,
        duration = time,
        complexity = difficulty,
        rating = review,
        imageUrl = mainPhoto
    )
}