package com.example.travellocal.presentation.tripdetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travellocal.domain.model.TripDetails
import com.example.travellocal.domain.usecase.GetTripDetailsUseCase
import com.example.travellocal.domain.usecase.ToggleFavouriteUseCase
import com.example.travellocal.domain.repository.FavouriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import dagger.hilt.android.qualifiers.ApplicationContext

data class TripDetailsState(
    val details: TripDetails? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isFavourite: Boolean = false
)

@HiltViewModel
class TripDetailsViewModel @Inject constructor(
    private val getTripDetailsUseCase: GetTripDetailsUseCase,
    private val toggleFavouriteUseCase: ToggleFavouriteUseCase,
    private val favouriteRepository: FavouriteRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _state = MutableStateFlow(TripDetailsState())
    val state: StateFlow<TripDetailsState> = _state

    private val currentTripId = MutableStateFlow<Int?>(null)

    init {
        currentTripId
            .filterNotNull()
            .flatMapLatest { tripId ->
                favouriteRepository.isFavourite(tripId)
            }
            .onEach { isFav ->
                _state.update { it.copy(isFavourite = isFav) }
            }
            .launchIn(viewModelScope)
    }

    fun loadDetails(tripId: Int) {
        if (_state.value.details != null && _state.value.details?.id == tripId) return

        _state.update { it.copy(isLoading = true, error = null) }
        currentTripId.value = tripId

        viewModelScope.launch {
            val result = getTripDetailsUseCase(tripId)

            result.onSuccess { details ->
                _state.update { it.copy(details = details, isLoading = false) }
            }.onFailure { e ->
                _state.update { it.copy(error = e.message, isLoading = false) }
            }
        }
    }

    fun toggleFavourite(tripId: Int) {
        val currentState = _state.value

        if (currentState.details?.id != tripId) return

        viewModelScope.launch {
            toggleFavouriteUseCase(
                tripId = tripId,
                isCurrentlyFavourite = currentState.isFavourite
            )
        }
    }

    fun startJourney(details: TripDetails) {
        val urlString = details.gpsFileUrl

        if (urlString.isNullOrBlank()) {
            _state.update { it.copy(error = "Map link is missing.") }
            return
        }

        _state.update { it.copy(error = null) }

        try {
            val uri = Uri.parse(urlString)

            val builder = CustomTabsIntent.Builder()
            val customTabsIntent = builder.build()

            customTabsIntent.intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

            customTabsIntent.launchUrl(context, uri)

        } catch (e: Exception) {
            _state.update { it.copy(error = "Failed to open link: ${e.message}. Try checking the URL format.") }
        }
    }
}