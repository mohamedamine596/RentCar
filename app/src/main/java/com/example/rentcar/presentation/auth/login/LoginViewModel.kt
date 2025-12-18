package com.example.rentcar.presentation.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rentcar.core.util.Resource
import com.example.rentcar.core.util.UiState
import com.example.rentcar.domain.model.User
import com.example.rentcar.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LoginState(
    val email: String = "",
    val password: String = "",
    val emailError: String = "",
    val passwordError: String = "",
    val isLoading: Boolean = false,
    val loginSuccess: User? = null,
    val errorMessage: String = ""
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state: StateFlow<LoginState> = _state.asStateFlow()

    fun onEmailChange(email: String) {
        _state.value = _state.value.copy(
            email = email,
            emailError = ""
        )
    }

    fun onPasswordChange(password: String) {
        _state.value = _state.value.copy(
            password = password,
            passwordError = ""
        )
    }

    fun login() {
        android.util.Log.d("LoginViewModel", "=== LOGIN BUTTON CLICKED ===")
        android.util.Log.d("LoginViewModel", "Email: ${_state.value.email}")
        android.util.Log.d("LoginViewModel", "Password length: ${_state.value.password.length}")

        if (!validateInput()) {
            android.util.Log.w("LoginViewModel", "Validation failed")
            return
        }

        viewModelScope.launch {
            android.util.Log.d("LoginViewModel", "Starting login coroutine...")
            authRepository.login(
                email = _state.value.email,
                password = _state.value.password
            ).collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        android.util.Log.d("LoginViewModel", "Login loading...")
                        _state.value = _state.value.copy(
                            isLoading = true,
                            errorMessage = ""
                        )
                    }
                    is Resource.Success -> {
                        android.util.Log.d("LoginViewModel", "Login success! User: ${result.data?.firstName}")
                        _state.value = _state.value.copy(
                            isLoading = false,
                            loginSuccess = result.data
                        )
                    }
                    is Resource.Error -> {
                        android.util.Log.e("LoginViewModel", "Login error: ${result.message}")
                        _state.value = _state.value.copy(
                            isLoading = false,
                            errorMessage = result.message ?: "Login failed"
                        )
                    }
                }
            }
        }
    }

    private fun validateInput(): Boolean {
        var isValid = true

        if (_state.value.email.isBlank()) {
            _state.value = _state.value.copy(emailError = "Email is required")
            isValid = false
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(_state.value.email).matches()) {
            _state.value = _state.value.copy(emailError = "Invalid email format")
            isValid = false
        }

        if (_state.value.password.isBlank()) {
            _state.value = _state.value.copy(passwordError = "Password is required")
            isValid = false
        } else if (_state.value.password.length < 6) {
            _state.value = _state.value.copy(passwordError = "Password must be at least 6 characters")
            isValid = false
        }

        return isValid
    }

    fun clearError() {
        _state.value = _state.value.copy(errorMessage = "")
    }
}

