package com.example.firstchallenge.feature_home.presentation.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.feature_home.presentation.viewmodel.MainViewmodel
import dagger.hilt.android.AndroidEntryPoint

/**
 * A simple [Fragment] subclass.
 * Use the [MyProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
@AndroidEntryPoint
class MyProfileFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private val viewmodel: MainViewmodel by activityViewModels()





    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        return ComposeView(requireContext()).apply {
            setContent {
                val userState = viewmodel.state.collectAsState()
                val user = userState.value.user
                ProfileScreen(user)
            }

        }
    }


    @Composable
    fun ProfileScreen(user: User?) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Email: ${user?.email}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "First Name: ${user?.firstName}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Last Name: ${user?.lastName}", fontSize = 18.sp)
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun PreviewProfileScreen() {
        ProfileScreen(User("khaledassidi241@gmail.com", "Kotlin123", "Khaled", "Assidi"))
    }



}