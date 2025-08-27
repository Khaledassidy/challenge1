package com.example.firstchallenge.feature_home.presentation.event

sealed class HomeEffect {
    data object NavigateToLogin : HomeEffect()
    data class ShowMessage(val message: String) : HomeEffect()
}
