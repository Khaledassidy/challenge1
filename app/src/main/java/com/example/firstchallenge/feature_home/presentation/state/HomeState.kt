package com.example.firstchallenge.feature_home.presentation.state

import com.example.firstchallenge.core.model.User

data class HomeState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val isLoggedIn: Boolean = true
)