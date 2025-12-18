package com.example.rentcar.presentation.customer.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.core.util.UiState
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeState(
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val featuredVehicles: List<Vehicle> = emptyList(),
    val recommendedVehicles: List<Vehicle> = emptyList(),
    val categories: List<String> = listOf("All", "Economy", "Compact", "Sedan", "SUV", "Luxury", "Sports"),
    val isLoadingFeatured: Boolean = false,
    val isLoadingRecommended: Boolean = false,
    val errorMessage: String = ""
)

@HiltViewModel
class CustomerHomeViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        loadFeaturedVehicles()
        loadRecommendedVehicles()
    }

    fun onSearchQueryChange(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
    }

    fun onCategorySelected(category: String) {
        _state.value = _state.value.copy(
            selectedCategory = if (category == "All") null else category
        )
    }

    private fun loadFeaturedVehicles() {
        viewModelScope.launch {
            vehicleRepository.getFeaturedVehicles().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoadingFeatured = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            featuredVehicles = result.data ?: emptyList(),
                            isLoadingFeatured = false
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoadingFeatured = false,
                            errorMessage = result.message ?: "Failed to load featured vehicles"
                        )
                    }
                }
            }
        }
    }

    private fun loadRecommendedVehicles() {
        viewModelScope.launch {
            vehicleRepository.getRecommendedVehicles().collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoadingRecommended = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            recommendedVehicles = result.data ?: emptyList(),
                            isLoadingRecommended = false
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoadingRecommended = false,
                            errorMessage = result.message ?: "Failed to load recommendations"
                        )
                    }
                }
            }
        }
    }

    fun refresh() {
        loadFeaturedVehicles()
        loadRecommendedVehicles()
    }
}

