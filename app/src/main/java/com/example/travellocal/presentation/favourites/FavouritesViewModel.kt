package com.example.travellocal.presentation.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.usecase.GetFavouriteTripsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavouritesState(
    val trips: List<Trip> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val getFavouriteTripsUseCase: GetFavouriteTripsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavouritesState())
    val state: StateFlow<FavouritesState> = _state

    init {
        loadFavourites()
    }

    private fun loadFavourites() {
        viewModelScope.launch {
            getFavouriteTripsUseCase()
                .onStart { _state.update { it.copy(isLoading = true, error = null) } }
                .catch { e -> _state.update { it.copy(error = e.message, isLoading = false) } }
                .collect { result ->
                    result.onSuccess { trips ->
                        _state.update { it.copy(trips = trips, isLoading = false, error = null) }
                    }.onFailure { e ->
                        _state.update { it.copy(error = e.message, isLoading = false) }
                    }
                }
        }
    }

    fun refreshFavourites() {
        loadFavourites()
    }
}
