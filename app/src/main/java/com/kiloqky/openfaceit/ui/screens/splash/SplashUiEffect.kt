package com.kiloqky.openfaceit.ui.screens.splash

sealed interface SplashUiEffect {
    data object NavigateToMain : SplashUiEffect
    data object NavigateToLogin : SplashUiEffect
}