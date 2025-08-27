package com.example.firstchallenge.feature_home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstchallenge.feature_home.domain.model.MyPost
import com.example.firstchallenge.feature_home.domain.usecase.GetMyPostsUseCase
import com.example.firstchallenge.feature_home.presentation.event.MyPostEffect
import com.example.firstchallenge.feature_home.presentation.event.MyPostsEvent
import com.example.firstchallenge.feature_home.presentation.state.MyPostsState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyPostsViewModel  @Inject constructor(private val getMyPostsUseCase: GetMyPostsUseCase):ViewModel(){

    private val _state = MutableStateFlow(MyPostsState())
    val state: StateFlow<MyPostsState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<MyPostEffect>()
    val effect: SharedFlow<MyPostEffect> = _effect.asSharedFlow()

    fun onEvent(event: MyPostsEvent) {
        when (event) {
            is MyPostsEvent.LoadPosts -> fetchPosts()
            is MyPostsEvent.OnPostSelected -> onPostClicked(event.post)
        }
    }

    fun onPostClicked(post: MyPost) {
        viewModelScope.launch {
            _effect.emit(MyPostEffect.ShowSnackbar("Selected:  ${post.id} ${post.title}"))

        }
    }
    private fun fetchPosts() {
        viewModelScope.launch {
            _state.value=_state.value.copy(isLoading = true)
           val result= getMyPostsUseCase(Unit)
               result.onSuccess {
                _state.value=_state.value.copy(
                    isLoading = false,
                    posts = result.getOrThrow(),
                    error = null
                )

            }.onFailure { throwable ->
                   _state.value = _state.value.copy(
                       isLoading = false,
                       posts = emptyList(),
                       error = throwable.message
                   )

               }


        }


    }



    }