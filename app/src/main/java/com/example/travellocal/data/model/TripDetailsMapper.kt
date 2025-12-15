package com.example.travellocal.data.model

import com.example.travellocal.domain.model.TripDetails

fun TripDetailsDto.toDomain(): TripDetails {
    return TripDetails(
        id = id,
        title = name,
        description = info,
        altitude = metr,
        duration = time,
        complexity = difficulty,
        rating = review,
        price = price,
        photoUrls = photos,
        gpsFileUrl = gpsUrl
    )
}