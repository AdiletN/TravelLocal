package com.example.travellocal.domain.model

data class User(
    val id: Int,
    val email: String,
    val name: String? = null,
    val department: String? = null,
    val phone: String? = null,
    val isAuth: Boolean = false
)