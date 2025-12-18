package com.example.rentcar.presentation.customer.vehicles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VehicleListState(
    val vehicles: List<Vehicle> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategory: String? = null,
    val minPrice: Double? = null,
    val maxPrice: Double? = null
)

@HiltViewModel
class VehicleListViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository
) : ViewModel() {

    private val _state = MutableStateFlow(VehicleListState())
    val state: StateFlow<VehicleListState> = _state.asStateFlow()

    init {
        loadVehicles()
    }

    fun loadVehicles() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)
            
            vehicleRepository.getAllVehicles(
                category = _state.value.selectedCategory,
                minPrice = _state.value.minPrice,
                maxPrice = _state.value.maxPrice
            ).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        val vehicles = result.data ?: emptyList()
                        val filteredVehicles = if (_state.value.searchQuery.isNotBlank()) {
                            vehicles.filter { vehicle ->
                                vehicle.name.contains(_state.value.searchQuery, ignoreCase = true) ||
                                vehicle.brand.contains(_state.value.searchQuery, ignoreCase = true) ||
                                vehicle.category.contains(_state.value.searchQuery, ignoreCase = true)
                            }
                        } else {
                            vehicles
                        }
                        _state.value = _state.value.copy(
                            vehicles = filteredVehicles,
                            isLoading = false,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = result.message ?: "Erreur lors du chargement des véhicules"
                        )
                    }
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        loadVehicles()
    }

    fun updateCategory(category: String?) {
        _state.value = _state.value.copy(selectedCategory = category)
        loadVehicles()
    }

    fun updatePriceRange(minPrice: Double?, maxPrice: Double?) {
        _state.value = _state.value.copy(minPrice = minPrice, maxPrice = maxPrice)
        loadVehicles()
    }

    fun clearFilters() {
        _state.value = _state.value.copy(
            searchQuery = "",
            selectedCategory = null,
            minPrice = null,
            maxPrice = null
        )
        loadVehicles()
    }
}

