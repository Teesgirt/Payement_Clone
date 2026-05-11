package com.payementclone.presentation.splash

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.payementclone.data.local.SessionManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _startDestination =
        MutableStateFlow("login")

    val startDestination:
            StateFlow<String> =
        _startDestination

    fun checkLoginState(
        context: Context
    ) {

        viewModelScope.launch {

            delay(2000)

            val sessionManager =
                SessionManager(context)

            _startDestination.value =

                if (
                    sessionManager.isLoggedIn()
                ) {

                    "biometric_auth"

                } else {

                    "login"
                }
        }
    }
}