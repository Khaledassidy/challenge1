package com.example.firstchallenge.feature_authntication.presentation.event

sealed class LoginEffect {
    data object NavigateToMain : LoginEffect()
    data class ShowError(val message: String) : LoginEffect()


}