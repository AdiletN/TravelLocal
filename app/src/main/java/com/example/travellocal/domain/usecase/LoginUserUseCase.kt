package com.example.travellocal.domain.usecase

import com.example.travellocal.data.model.UserEntity
import com.example.travellocal.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(email: String, passwordHash: String): Result<UserEntity> {
        return repository.loginUser(email, passwordHash)
    }
}