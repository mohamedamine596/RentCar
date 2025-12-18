package com.example.rentcar.presentation.auth.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RegisterState(
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val phone: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val registerSuccess: Boolean = false,
    val passwordVisible: Boolean = false,
    val confirmPasswordVisible: Boolean = false
)

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state: StateFlow<RegisterState> = _state.asStateFlow()

    fun updateEmail(email: String) {
        _state.value = _state.value.copy(email = email, error = null)
    }

    fun updatePassword(password: String) {
        _state.value = _state.value.copy(password = password, error = null)
    }

    fun updateConfirmPassword(confirmPassword: String) {
        _state.value = _state.value.copy(confirmPassword = confirmPassword, error = null)
    }

    fun updateFirstName(firstName: String) {
        _state.value = _state.value.copy(firstName = firstName, error = null)
    }

    fun updateLastName(lastName: String) {
        _state.value = _state.value.copy(lastName = lastName, error = null)
    }

    fun updatePhone(phone: String) {
        _state.value = _state.value.copy(phone = phone, error = null)
    }

    fun togglePasswordVisibility() {
        _state.value = _state.value.copy(passwordVisible = !_state.value.passwordVisible)
    }

    fun toggleConfirmPasswordVisibility() {
        _state.value = _state.value.copy(confirmPasswordVisible = !_state.value.confirmPasswordVisible)
    }

    fun register() {
        // Validation
        if (_state.value.email.isBlank()) {
            _state.value = _state.value.copy(error = "L'email est requis")
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(_state.value.email).matches()) {
            _state.value = _state.value.copy(error = "Email invalide")
            return
        }

        if (_state.value.password.isBlank()) {
            _state.value = _state.value.copy(error = "Le mot de passe est requis")
            return
        }

        if (_state.value.password.length < 6) {
            _state.value = _state.value.copy(error = "Le mot de passe doit contenir au moins 6 caractères")
            return
        }

        if (_state.value.password != _state.value.confirmPassword) {
            _state.value = _state.value.copy(error = "Les mots de passe ne correspondent pas")
            return
        }

        if (_state.value.firstName.isBlank()) {
            _state.value = _state.value.copy(error = "Le prénom est requis")
            return
        }

        if (_state.value.lastName.isBlank()) {
            _state.value = _state.value.copy(error = "Le nom est requis")
            return
        }

        if (_state.value.phone.isBlank()) {
            _state.value = _state.value.copy(error = "Le numéro de téléphone est requis")
            return
        }

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null)

            authRepository.register(
                email = _state.value.email,
                password = _state.value.password,
                firstName = _state.value.firstName,
                lastName = _state.value.lastName,
                phone = _state.value.phone
            ).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isLoading = true)
                    }
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            registerSuccess = true,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isLoading = false,
                            error = result.message ?: "Erreur lors de l'inscription"
                        )
                    }
                }
            }
        }
    }

    fun clearError() {
        _state.value = _state.value.copy(error = null)
    }
}

