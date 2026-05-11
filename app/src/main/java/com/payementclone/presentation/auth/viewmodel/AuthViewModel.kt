package com.payementclone.presentation.auth.viewmodel

import android.app.Activity
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.payementclone.data.repository.impl.AuthRepositoryImpl
import com.payementclone.data.auth.AuthState
import com.payementclone.presentation.shared.AuthUiState

class AuthViewModel : ViewModel() {

    private val repository = AuthRepositoryImpl()

    val uiState = mutableStateOf(
        AuthUiState()
    )

    fun sendOtp(
        phone: String,
        activity: Activity
    ) {

        repository.sendOtp(
            phone = phone,
            activity = activity
        ) { state ->

            when (state) {

                is AuthState.Loading -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = true
                        )
                }

                is AuthState.Success -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            isSuccess = true,
                            message = state.message
                        )
                }

                is AuthState.Error -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            error = state.error
                        )
                }

                else -> {}
            }
        }
    }

    fun verifyOtp(
        otp: String
    ) {

        repository.verifyOtp(
            otp = otp
        ) { state ->

            when (state) {

                is AuthState.Loading -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = true
                        )
                }

                is AuthState.Success -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            isSuccess = true,
                            message = state.message
                        )
                }

                is AuthState.Error -> {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            error = state.error
                        )
                }

                else -> {}
            }
        }
    }

    fun resetState() {

        uiState.value = AuthUiState()
    }
}