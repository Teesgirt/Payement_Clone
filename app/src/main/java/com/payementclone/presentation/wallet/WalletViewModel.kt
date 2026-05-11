package com.payementclone.presentation.wallet

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.payementclone.data.repository.ApiWalletRepository
import kotlinx.coroutines.launch

class WalletViewModel : ViewModel() {

    private val repository =
        ApiWalletRepository()

    val uiState =
        mutableStateOf(
            WalletUiState()
        )

    init {

        fetchWalletBalance()
    }

    fun fetchWalletBalance() {

        viewModelScope.launch {

            uiState.value =
                uiState.value.copy(
                    isLoading = true
                )

            try {

                val response =
                    repository.getWalletBalance()

                if (response.isSuccessful &&
                    response.body() != null
                ) {

                    val wallet =
                        response.body()!!.data

                    if (wallet != null) {

                        uiState.value =
                            uiState.value.copy(
                                isLoading = false,
                                balance = wallet.balance,
                                currency = wallet.currency
                            )
                    }

                } else {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            error = "Failed to load wallet"
                        )
                }

            } catch (e: Exception) {

                uiState.value =
                    uiState.value.copy(
                        isLoading = false,
                        error = e.message ?: "Unknown Error"
                    )
            }
        }
    }
}