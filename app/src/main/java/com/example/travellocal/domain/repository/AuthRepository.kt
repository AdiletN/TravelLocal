package com.example.travellocal.domain.repository

import com.example.travellocal.data.model.UserEntity
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun registerUser(email: String, passwordHash: String): Result<Boolean>
    suspend fun loginUser(email: String, passwordHash: String): Result<UserEntity>
    suspend fun logoutUser(userId: Int)
    fun getAuthenticatedUserFlow(): Flow<UserEntity?>
}