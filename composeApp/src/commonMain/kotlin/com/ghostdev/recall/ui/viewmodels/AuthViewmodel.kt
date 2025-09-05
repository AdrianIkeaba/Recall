package com.ghostdev.recall.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ghostdev.recall.domain.core.onError
import com.ghostdev.recall.domain.core.onSuccess
import com.ghostdev.recall.domain.models.User
import com.ghostdev.recall.domain.repositories.AuthRepository
import com.ghostdev.recall.ui.uiStates.AuthUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewmodel(
    private val authRepository: AuthRepository
): ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun signInWithEmail(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            authRepository.signInWithEmail(email, password)
                .onSuccess { user ->
                    if (user.name.isNullOrBlank()) {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            navigateToNameInput = true
                        )
                    } else {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            navigateToHome = true
                        )
                    }
                }
                .onError { error ->
                    // create account if login fails
                    signUpWithEmail(email, password)
                }
        }
    }

    private fun signUpWithEmail(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            authRepository.signUpWithEmail(email, password)
                .onSuccess { user ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        navigateToNameInput = true
                    )
                }
                .onError { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = error.message
                    )
                }
        }
    }

    fun updateUserName(name: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            authRepository.updateUserName(name)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        navigateToPaywall = true
                    )
                }
                .onError { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        navigateToPaywall = false,
                        errorMessage = error.message
                    )
                }
        }
    }

    fun updateUiState(uiState: AuthUiState) {
        _uiState.value = uiState
    }

    fun resetUiState(){
        _uiState.value = _uiState.value.copy(
            isLoading = false,
            navigateToNameInput = false,
            navigateToHome = false,
            navigateToPaywall = false,
            errorMessage = null
        )
    }


    fun signOut() = viewModelScope.launch {
        authRepository.signOut()
    }

    fun getCurrentUser() = viewModelScope.launch {
            authRepository.getCurrentUser()
    }
    fun isUserAuthenticated() = authRepository.isUserAuthenticated()

}