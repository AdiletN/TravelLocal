package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke() {
        repository.logoutUser(0)
    }
}
