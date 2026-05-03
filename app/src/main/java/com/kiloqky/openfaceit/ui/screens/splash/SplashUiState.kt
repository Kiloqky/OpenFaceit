package com.kiloqky.openfaceit.ui.screens.splash

sealed interface SplashUiState {
    data object Loading: SplashUiState
    data object Error: SplashUiState
}