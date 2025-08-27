package com.example.firstchallenge.feature_splash.presentation.event


sealed class SplashEffect {
    data object NavigateToMain : SplashEffect()
    data object NavigateToLogin : SplashEffect()
    data class ShowError(val message: String) : SplashEffect()



}