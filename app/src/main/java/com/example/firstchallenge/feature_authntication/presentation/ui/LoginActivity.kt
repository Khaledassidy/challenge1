package com.example.firstchallenge.feature_authntication.presentation.ui

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.firstchallenge.core.base.BaseActivity
import com.example.firstchallenge.core.model.User
import com.example.firstchallenge.databinding.ActivityLoginBinding
import com.example.firstchallenge.feature_authntication.presentation.event.LoginEffect
import com.example.firstchallenge.feature_authntication.presentation.event.LoginEvent
import com.example.firstchallenge.feature_authntication.presentation.viewmodel.LoginViewModel
import com.example.firstchallenge.feature_home.presentation.ui.HomeActivity
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class LoginActivity : BaseActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
        observeViewModel()


    }


    private fun setupListeners() = with(binding) {
        emailInputEdittext.doOnTextChanged { _, _, _, _ ->
            emailInputLayout.error = null
        }
        passwordInputEdittext.doOnTextChanged { _, _, _, _ ->
            nameInputLayout.error = null
        }
        nameInputEdittext.doOnTextChanged { _, _, _, _ ->
            nameInputLayout.error = null
        }

        lastnameInputEdittext.doOnTextChanged { _, _, _, _ ->
            lastnameInputLayout.error = null
        }
        login.setOnClickListener {
            validateAndLogin()

        }
    }

    private fun validateAndLogin() = with(binding) {
        val name = nameInputEdittext.text.toString().trim()
        val lastName = lastnameInputEdittext.text.toString().trim()
        val email = emailInputEdittext.text.toString().trim()
        val password = passwordInputEdittext.text.toString().trim()

        nameInputLayout.error = null
        lastnameInputLayout.error = null
        emailInputLayout.error = null
        passwordInputLayout.error = null

        when {
            name.isBlank() -> {
                nameInputLayout.error = "Name is required"
                nameInputEdittext.requestFocus()
            }

            lastName.isBlank() -> {
                lastnameInputLayout.error = "LastName is required"
                lastnameInputEdittext.requestFocus()
            }

            email.isBlank() -> {
                emailInputLayout.error = "Email is required"
                emailInputEdittext.requestFocus()
            }

            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                emailInputLayout.error = "Enter a valid email"
                emailInputEdittext.requestFocus()
            }

            password.isBlank() -> {
                passwordInputLayout.error = "Password is required"
                passwordInputEdittext.requestFocus()
            }

            password.length < 6 -> {
                passwordInputLayout.error = "Password must be at least 6 characters"
                passwordInputEdittext.requestFocus()
            }

            else -> {
                login.isEnabled = false
                emailInputEdittext.isEnabled = false
                passwordInputEdittext.isEnabled = false
                val user = User(email, password, name, lastName)
                viewModel.onEvent(LoginEvent.Login(user))
            }
        }
    }


    private fun observeViewModel() {
        lifecycleScope.launch {
            lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.state.collect { state ->
                        showProgress(state.isLoggingIn)
                        binding.login.isEnabled = !state.isLoggingIn
                        binding.emailInputEdittext.isEnabled = !state.isLoggingIn
                        binding.passwordInputEdittext.isEnabled = !state.isLoggingIn
                    }
                }
                launch {
                    viewModel.effect.collect { effect ->
                        when (effect) {
                            is LoginEffect.NavigateToMain -> navigateToMain()
                            is LoginEffect.ShowError -> showError(effect.message)
                        }
                    }
                }
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
        finish()
    }

    private fun showError(error: String) {
        Snackbar.make(binding.root, error, Snackbar.LENGTH_SHORT).show()
    }


}