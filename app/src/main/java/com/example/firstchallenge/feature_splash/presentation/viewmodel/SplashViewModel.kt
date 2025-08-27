package com.example.firstchallenge.feature_splash.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstchallenge.feature_splash.domain.usecase.SplashUseCase
import com.example.firstchallenge.feature_splash.presentation.event.SplashEffect
import com.example.firstchallenge.feature_splash.presentation.state.LoginCheckState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val splashUseCase: SplashUseCase
): ViewModel() {




    private val _state = MutableStateFlow(LoginCheckState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<SplashEffect>()
    val effect = _effect.asSharedFlow()

    init {
        checkLogin()
    }





    private fun checkLogin() {
        viewModelScope.launch {
            delay(1500L)
            val result = splashUseCase(Unit)

            result.onSuccess { loggedIn ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    isLoggedIn = loggedIn
                )
                _effect.emit(
                    if (loggedIn) SplashEffect.NavigateToMain
                    else SplashEffect.NavigateToLogin
                )
            }.onFailure { error ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    isLoggedIn = false,
                    checkError = error.message ?: "Login check failed"
                )
                _effect.emit(
                    SplashEffect.ShowError(error.message ?: "Login check failed")
                )
            }
        }
    }






}
