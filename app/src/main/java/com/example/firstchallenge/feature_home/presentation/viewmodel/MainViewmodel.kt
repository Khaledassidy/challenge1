package com.example.firstchallenge.feature_home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstchallenge.feature_home.domain.usecase.GetUserUseCase
import com.example.firstchallenge.feature_home.domain.usecase.LogoutUseCase
import com.example.firstchallenge.feature_home.presentation.event.HomeEffect
import com.example.firstchallenge.feature_home.presentation.state.HomeState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewmodel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {


    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private val _effect = MutableSharedFlow<HomeEffect>()
    val effect = _effect.asSharedFlow()


    init {
        loadUser()
    }


    private fun loadUser() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            val result = getUserUseCase(Unit)

            _state.value = _state.value.copy(
                user = result.getOrNull(),
                isLoading = false
            )
        }
    }

    fun logout() {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            delay(1500L)
            logoutUseCase(Unit).onSuccess {
                _state.value = _state.value.copy(
                    user = null,
                    isLoggedIn = false
                )
                _effect.emit(HomeEffect.NavigateToLogin)
                _effect.emit(HomeEffect.ShowMessage("Logged out successfully"))
            }.onFailure { error ->
                _effect.emit(HomeEffect.ShowMessage(error.message ?: "Logout failed"))
            }
        }
    }


}