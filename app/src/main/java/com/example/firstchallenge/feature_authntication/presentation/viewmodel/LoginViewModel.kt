package com.example.firstchallenge.feature_authntication.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.feature_authntication.domain.usecase.LoginUseCase
import com.example.firstchallenge.feature_authntication.presentation.event.LoginEffect
import com.example.firstchallenge.feature_authntication.presentation.event.LoginEvent
import com.example.firstchallenge.feature_authntication.presentation.state.UserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {




    private val _state = MutableStateFlow(UserState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<LoginEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.Login -> login(event.user)
        }
    }

    fun login(user: User) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoggingIn = true)

            val result = loginUseCase(user)

            result
                .onSuccess {
                    _state.value = _state.value.copy(
                        isLoggingIn = false,
                        isLoggedIn = true,
                        user = user
                    )
                    _effect.emit(LoginEffect.NavigateToMain)
                }
                .onFailure { error ->
                    _state.value = _state.value.copy(
                        isLoggingIn = false,
                        isLoggedIn = false
                    )
                    _effect.emit(LoginEffect.ShowError(error.message ?: "Login failed"))
                }
        }
    }













}
