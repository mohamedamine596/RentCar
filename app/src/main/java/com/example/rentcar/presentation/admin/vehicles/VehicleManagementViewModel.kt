package com.example.rentcar.presentation.admin.vehicles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.model.Vehicle
import com.example.rentcar.domain.model.VehicleStatus
import com.example.rentcar.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class VehicleManagementState(
    val vehicles: List<Vehicle> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val selectedVehicle: Vehicle? = null,
    val isAddingVehicle: Boolean = false,
    val isUpdatingVehicle: Boolean = false,
    val isDeletingVehicle: Boolean = false,
    val operationSuccess: Boolean = false,
    val operationMessage: String? = null,
    val searchQuery: String = "",
    val filterCategory: String? = null
)

@HiltViewModel
class VehicleManagementViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository
) : ViewModel() {

    private val _state = MutableStateFlow(VehicleManagementState())
    val state: StateFlow<VehicleManagementState> = _state.asStateFlow()

    init {
        loadVehicles()
    }

    fun loadVehicles() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            vehicleRepository.getAllVehicles(
                category = _state.value.filterCategory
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
                                vehicle.model.contains(_state.value.searchQuery, ignoreCase = true)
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

    fun addVehicle(vehicle: Vehicle) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isAddingVehicle = true, error = null, operationSuccess = false)

            vehicleRepository.addVehicle(vehicle).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isAddingVehicle = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isAddingVehicle = false,
                            operationSuccess = true,
                            operationMessage = "Véhicule ajouté avec succès"
                        )
                        loadVehicles() // Reload the list
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isAddingVehicle = false,
                            error = result.message ?: "Erreur lors de l'ajout du véhicule"
                        )
                    }
                }
            }
        }
    }

    fun updateVehicle(vehicle: Vehicle) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isUpdatingVehicle = true, error = null, operationSuccess = false)

            vehicleRepository.updateVehicle(vehicle).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isUpdatingVehicle = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isUpdatingVehicle = false,
                            operationSuccess = true,
                            operationMessage = "Véhicule mis à jour avec succès",
                            selectedVehicle = null
                        )
                        loadVehicles() // Reload the list
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isUpdatingVehicle = false,
                            error = result.message ?: "Erreur lors de la mise à jour du véhicule"
                        )
                    }
                }
            }
        }
    }

    fun deleteVehicle(vehicleId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isDeletingVehicle = true, error = null, operationSuccess = false)

            vehicleRepository.deleteVehicle(vehicleId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isDeletingVehicle = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isDeletingVehicle = false,
                            operationSuccess = true,
                            operationMessage = "Véhicule supprimé avec succès"
                        )
                        loadVehicles() // Reload the list
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isDeletingVehicle = false,
                            error = result.message ?: "Erreur lors de la suppression du véhicule"
                        )
                    }
                }
            }
        }
    }

    fun selectVehicle(vehicle: Vehicle?) {
        _state.value = _state.value.copy(selectedVehicle = vehicle)
    }

    fun updateSearchQuery(query: String) {
        _state.value = _state.value.copy(searchQuery = query)
        loadVehicles()
    }

    fun updateFilterCategory(category: String?) {
        _state.value = _state.value.copy(filterCategory = category)
        loadVehicles()
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }

    fun clearOperationMessage() {
        _state.value = _state.value.copy(operationSuccess = false, operationMessage = null)
    }
}

