package com.example.travellocal.domain.usecase

import com.example.travellocal.domain.repository.AuthRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAuthStatusUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke() = repository.getAuthenticatedUserFlow().map { user ->
        user != null
    }
}