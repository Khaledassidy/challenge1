package com.example.firstchallenge.feature_authntication.presentation.event

import com.example.firstchallenge.core.model.User

sealed class LoginEvent {
    data class Login(val user: User) : LoginEvent()

}