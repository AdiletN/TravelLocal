package com.example.travellocal.presentation.root

import androidx.lifecycle.ViewModel
import com.example.travellocal.domain.usecase.AuthUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class RootViewModel @Inject constructor(
    authUseCases: AuthUseCases
) : ViewModel() {
    val isAuthenticated = authUseCases.getAuthStatus()
}