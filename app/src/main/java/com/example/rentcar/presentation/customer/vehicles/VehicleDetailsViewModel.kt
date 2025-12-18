package com.example.rentcar.presentation.customer.vehicles

import androidx.lifecycle.SavedStateHandle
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

data class VehicleDetailsState(
    val vehicle: Vehicle? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class VehicleDetailsViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(VehicleDetailsState())
    val state: StateFlow<VehicleDetailsState> = _state.asStateFlow()

    init {
        val vehicleId = savedStateHandle.get<String>("vehicleId")
        vehicleId?.let { loadVehicle(it) }
    }

    private fun loadVehicle(vehicleId: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            vehicleRepository.getVehicleById(vehicleId).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            vehicle = result.data,
                            isLoading = false,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = result.message ?: "Erreur lors du chargement du véhicule"
                        )
                    }
                }
            }
        }
    }
}

