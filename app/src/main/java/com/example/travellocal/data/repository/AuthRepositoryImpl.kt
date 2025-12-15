package com.example.travellocal.data.repository

import com.example.travellocal.data.database.UserDao
import com.example.travellocal.data.model.UserEntity
import com.example.travellocal.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : AuthRepository {

    override suspend fun registerUser(email: String, passwordHash: String): Result<Boolean> {
        val existingUser = userDao.getUserByEmail(email)
        return if (existingUser != null) {
            Result.failure(Exception("User already exists"))
        } else {
            val newUser = UserEntity(email = email, passwordHash = passwordHash, isAuth = true)
            val newId = userDao.insertUser(newUser)
            if (newId > 0) Result.success(true)
            else Result.failure(Exception("Registration failed"))
        }
    }

    override suspend fun loginUser(email: String, passwordHash: String): Result<UserEntity> {
        val user = userDao.getUserByEmail(email)
        return if (user != null && user.passwordHash == passwordHash) {
            val updatedUser = user.copy(isAuth = true)
            userDao.update(updatedUser)
            Result.success(updatedUser)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }

    override suspend fun logoutUser(userId: Int) {
        userDao.getAuthenticatedUser().collect { user ->
            if (user != null) userDao.update(user.copy(isAuth = false))
        }
    }

    override fun getAuthenticatedUserFlow(): Flow<UserEntity?> {
        return userDao.getAuthenticatedUser()
    }
}
