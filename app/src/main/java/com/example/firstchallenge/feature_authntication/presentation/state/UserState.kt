package com.example.firstchallenge.feature_authntication.presentation.state

import com.example.firstchallenge.core.model.User

data class UserState(
    val isLoggingIn: Boolean = false,
    val isLoggedIn: Boolean? = null,
    val user: User? = null
)