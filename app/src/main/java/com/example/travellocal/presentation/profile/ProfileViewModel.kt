package com.example.travellocal.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travellocal.data.model.UserEntity
import com.example.travellocal.domain.model.Profile
import com.example.travellocal.domain.usecase.AuthUseCases
import com.example.travellocal.domain.usecase.GetAuthUserEntityUseCase
import com.example.travellocal.domain.usecase.GetProfileDataUseCase
import com.example.travellocal.domain.usecase.UpdateProfileDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileState(
    val authEntity: UserEntity? = null,
    val profileData: Profile? = null,
    val isLoading: Boolean = true,
    val isSaving: Boolean = false,
    val error: String? = null,
    val saveSuccess: Boolean = false
)

val DepartmentChoices = listOf("SSBL", "SITAM", "EDU")

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val authUseCases: AuthUseCases,
    getAuthUserEntityUseCase: GetAuthUserEntityUseCase,
    getProfileDataUseCase: GetProfileDataUseCase,
    private val updateProfileDataUseCase: UpdateProfileDataUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state: StateFlow<ProfileState> = _state

    init {
        combine(
            getAuthUserEntityUseCase(),
            getProfileDataUseCase()
        ) { auth, profile ->
            _state.update {
                it.copy(
                    authEntity = auth,
                    profileData = profile,
                    isLoading = false,
                    error = null,
                    saveSuccess = false
                )
            }
        }.launchIn(viewModelScope)
    }

    fun saveProfile(updatedProfile: Profile) {
        val currentAuth = _state.value.authEntity ?: return

        _state.update { it.copy(isSaving = true, error = null, saveSuccess = false) }

        viewModelScope.launch {
            val profileWithId = updatedProfile.copy(userId = currentAuth.id)
            val result = updateProfileDataUseCase(profileWithId)

            result.onSuccess {
                _state.update {
                    it.copy(
                        isSaving = false,
                        saveSuccess = true,
                        error = null
                    )
                }
            }.onFailure { e ->
                _state.update {
                    it.copy(
                        isSaving = false,
                        error = "Failed to save profile: ${e.message}",
                        saveSuccess = false
                    )
                }
            }
        }
    }

    fun resetSaveStatus() {
        _state.update { it.copy(saveSuccess = false) }
    }
}