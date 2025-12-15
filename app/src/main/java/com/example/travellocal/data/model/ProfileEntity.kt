package com.example.travellocal.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profile_data")
data class ProfileEntity(
    @PrimaryKey
    val userId: Int,
    val name: String? = null,
    val department: String? = null,
    val phone: String? = null
)