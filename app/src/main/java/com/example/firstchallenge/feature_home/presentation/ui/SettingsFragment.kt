package com.example.firstchallenge.feature_home.presentation.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.firstchallenge.core.base.BaseActivity
import com.example.firstchallenge.databinding.FragmentSettingsBinding
import com.example.firstchallenge.feature_authntication.presentation.ui.LoginActivity
import com.example.firstchallenge.feature_home.presentation.event.HomeEffect
import com.example.firstchallenge.feature_home.presentation.viewmodel.MainViewmodel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private lateinit var binding: FragmentSettingsBinding

    private val viewmodel: MainViewmodel by activityViewModels()


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSettingsBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        binding.logout.setOnClickListener {
            viewmodel.logout()
        }


        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {

                launch {
                    viewmodel.state.collect { state ->
                        binding.logout.isEnabled = !state.isLoading
                        (activity as? BaseActivity)?.showProgress(state.isLoading)

                    }
                }

                launch {
                    viewmodel.effect.collect { effect ->
                        when (effect) {
                            is HomeEffect.NavigateToLogin -> navigateToLogin()
                            is HomeEffect.ShowMessage -> {
                                Toast.makeText(requireContext(), effect.message, Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }
                    }

                }

            }
        }


    }

    private fun navigateToLogin() {
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }


}