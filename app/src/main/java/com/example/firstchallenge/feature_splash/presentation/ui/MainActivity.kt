package com.example.firstchallenge.feature_splash.presentation.ui

import android.content.Intent
import android.os.Bundle

import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.firstchallenge.R
import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.databinding.ActivityMainBinding
import com.example.firstchallenge.feature_splash.presentation.viewmodel.SplashViewModel
import com.example.firstchallenge.feature_authntication.presentation.ui.LoginActivity
import com.example.firstchallenge.feature_home.presentation.ui.HomeActivity
import com.example.firstchallenge.feature_splash.presentation.event.SplashEffect
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val splashViewModel: SplashViewModel by viewModels()
    private lateinit var  binding:ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition {
            splashViewModel.state.value.isLoading
        }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        binding=ActivityMainBinding.inflate(layoutInflater)


        observeViewModel()








    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                splashViewModel.effect.collect { effect ->
                    when (effect) {
                        is SplashEffect.NavigateToLogin -> navigateTo(LoginActivity::class.java)
                        is SplashEffect.NavigateToMain -> navigateTo(HomeActivity::class.java)
                        is SplashEffect.ShowError -> showError(effect.message)

                    }
                }
            }
        }
    }

    private fun navigateTo(destination: Class<*>){
        startActivity(Intent(this, destination))
        finish()

    }

    private fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_SHORT).show()
    }



}