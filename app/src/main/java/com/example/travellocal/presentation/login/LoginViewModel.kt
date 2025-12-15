package com.example.travellocal.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travellocal.domain.usecase.AuthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authUseCases: AuthUseCases
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state

    fun onEmailChange(email: String) {
        _state.update { it.copy(email = email, error = null) }
    }

    fun onPasswordChange(password: String) {
        _state.update { it.copy(password = password, error = null) }
    }

    fun togglePasswordVisibility() {
        _state.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun login() {
        if (_state.value.email.isBlank() || _state.value.password.isBlank()) {
            _state.update { it.copy(error = "Email and password cannot be empty.") }
            return
        }

        val email = _state.value.email
        val password = _state.value.password

        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = authUseCases.loginUser(email, password)
            _state.update { it.copy(isLoading = false) }

            result.onSuccess {
                _state.update { it.copy(loginSuccess = true) }
            }.onFailure { e ->
                _state.update { it.copy(error = e.message ?: "Login failed. Check credentials.") }
            }
        }
    }

    fun clearError() {
        _state.update { it.copy(error = null) }
    }
}