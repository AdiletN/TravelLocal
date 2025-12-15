package com.example.travellocal.domain.usecase

import com.example.travellocal.data.database.ProfileDao
import com.example.travellocal.data.model.ProfileEntity
import com.example.travellocal.data.model.UserEntity
import com.example.travellocal.domain.model.Profile
import com.example.travellocal.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetAuthUserEntityUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(): Flow<UserEntity?> {
        return authRepository.getAuthenticatedUserFlow()
    }
}

class GetProfileDataUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val profileDao: ProfileDao
) {
    operator fun invoke(): Flow<Profile?> {
        return authRepository.getAuthenticatedUserFlow()
            .flatMapLatest { userEntity ->
                if (userEntity == null) flowOf(null)
                else profileDao.getProfile(userEntity.id)
                    .map { profileEntity ->
                        profileEntity?.let {
                            Profile(
                                userId = it.userId,
                                name = it.name,
                                department = it.department,
                                phone = it.phone
                            )
                        }
                    }
            }
    }
}

class UpdateProfileDataUseCase @Inject constructor(
    private val profileDao: ProfileDao
) {
    suspend operator fun invoke(profile: Profile): Result<Unit> {
        return try {
            val profileEntity = ProfileEntity(
                userId = profile.userId,
                name = profile.name,
                department = profile.department,
                phone = profile.phone
            )
            profileDao.saveProfile(profileEntity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
