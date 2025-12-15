package com.example.travellocal.presentation.register

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isLoading: Boolean = false,
    val registrationSuccess: Boolean = false,
    val error: String? = null
)