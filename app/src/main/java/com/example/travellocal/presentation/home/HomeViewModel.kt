package com.example.travellocal.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travellocal.domain.model.Trip
import com.example.travellocal.domain.usecase.AuthUseCases
import com.example.travellocal.domain.usecase.GetTripsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import com.example.travellocal.domain.model.*

data class HomeState(
    val trips: List<Trip> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentFilter: FilterOption? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val authUseCases: AuthUseCases,
    private val getTripsUseCase: GetTripsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state

    private var allTrips: List<Trip> = emptyList()

    init {
        loadTrips()
    }

    private fun loadTrips() {
        _state.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = getTripsUseCase()

            result.onSuccess { trips ->
                allTrips = trips

                _state.update { it.copy(
                    trips = trips,
                    isLoading = false
                ) }
            }.onFailure { e ->
                _state.update { it.copy(
                    error = "Error loading trips: ${e.message ?: "Unknown error"}",
                    isLoading = false
                ) }
            }
        }
    }

    fun applyFilter(filter: FilterOption) {
        _state.update { it.copy(currentFilter = filter) }
        sortAndFilterTrips()
    }

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        sortAndFilterTrips()
    }

    private fun sortAndFilterTrips() {
        val query = _state.value.searchQuery.trim().lowercase()
        val filter = _state.value.currentFilter

        var currentList = if (query.isBlank()) {
            allTrips
        } else {
            allTrips.filter { trip ->
                trip.title.lowercase().contains(query)
            }
        }

        if (filter != null) {
            currentList = applySorting(currentList, filter)
        }

        _state.update { it.copy(trips = currentList) }
    }

    private fun applySorting(list: List<Trip>, filter: FilterOption): List<Trip> {
        val sortedList = when (filter.type) {
            SortType.Review -> list.sortedBy { it.rating }
            SortType.Metr -> list.sortedBy { extractNumber(it.location) }
            SortType.Time -> list.sortedBy { extractNumber(it.duration) }
            SortType.Difficulty -> list.sortedBy { DifficultyMap[it.complexity] }
        }

        return if (filter.order == SortOrder.Descending) {
            sortedList.reversed()
        } else {
            sortedList
        }
    }

    private fun extractNumber(text: String): Double {
        return text.filter { it.isDigit() || it == '.' }.toDoubleOrNull() ?: 0.0
    }

    fun logout() {
        viewModelScope.launch {
            authUseCases.logoutUser()
        }
    }

    fun onTripClick(tripId: Int) {
        println("Trip clicked: $tripId")
    }
}