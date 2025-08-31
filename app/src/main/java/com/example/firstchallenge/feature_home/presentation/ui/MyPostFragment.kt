package com.example.firstchallenge.feature_home.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.firstchallenge.feature_home.domain.model.MyPost
import com.example.firstchallenge.feature_home.presentation.event.MyPostEffect
import com.example.firstchallenge.feature_home.presentation.event.MyPostsEvent
import com.example.firstchallenge.feature_home.presentation.viewmodel.MyPostsViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MyPostFragment : Fragment() {

    private val viewmodel: MyPostsViewModel by viewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                MyPostScreen()
            }
        }

    }


    @Composable
    fun MyPostScreen() {
        val state = viewmodel.state.collectAsState()
        val snackbarHostState = remember { SnackbarHostState() } // Remember snackbar state

        LaunchedEffect(Unit) {
            viewmodel.onEvent(MyPostsEvent.LoadPosts)
        }

        LaunchedEffect(true) {
            viewmodel.effect.collect { effect ->
                when (effect) {
                    is MyPostEffect.ShowSnackbar -> snackbarHostState.showSnackbar(effect.message)
                }
            }
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { it ->
            it
            Box(modifier = Modifier.fillMaxSize()) {
                if (state.value.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .size(48.dp)
                            .align(Alignment.Center),
                        color = Color(0xFF005DAC)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        itemsIndexed(state.value.posts) { _, post ->
                            PostItem(post) { viewmodel.onEvent(MyPostsEvent.OnPostSelected(it)) }
                        }
                    }
                }

                state.value.error?.let { errorMsg ->
                    Text(
                        text = errorMsg,
                        color = Color.Red,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(16.dp)
                    )
                }
            }
        }
    }


    @Composable
    fun PostItem(post: MyPost, onClick: (MyPost) -> Unit) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(16.dp)
                .clickable { onClick(post) },
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Id: ${post.id}", fontSize = 16.sp, color = Color.Black)
                Text("Title: ${post.title}", fontSize = 18.sp, color = Color.Black)
                Text("Body: ${post.body}", fontSize = 14.sp, color = Color.DarkGray)
            }
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun PreviewProfileScreen() {
        MyPostScreen()
    }

}