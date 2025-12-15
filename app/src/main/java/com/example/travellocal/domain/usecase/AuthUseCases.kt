package com.example.travellocal.domain.usecase

import javax.inject.Inject

data class AuthUseCases @Inject constructor(
    val registerUser: RegisterUserUseCase,
    val loginUser: LoginUserUseCase,
    val getAuthStatus: GetAuthStatusUseCase,
    val logoutUser: LogoutUserUseCase
)