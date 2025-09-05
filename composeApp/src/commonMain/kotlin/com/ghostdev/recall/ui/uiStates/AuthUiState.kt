package com.ghostdev.recall.ui.uiStates

data class AuthUiState(
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val navigateToNameInput: Boolean = false,
    val navigateToPaywall: Boolean = false,
    val navigateToHome: Boolean = false
)