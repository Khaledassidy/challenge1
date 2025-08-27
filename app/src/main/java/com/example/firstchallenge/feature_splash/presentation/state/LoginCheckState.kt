package com.example.firstchallenge.feature_splash.presentation.state

import com.example.firstchallenge.core.model.User

data class LoginCheckState(
    val user: User? = null,
    val isLoggedIn: Boolean? = null,
    val checkError: String? = null,
    val isLoading: Boolean = true
)