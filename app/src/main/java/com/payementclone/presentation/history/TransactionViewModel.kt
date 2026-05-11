package com.payementclone.presentation.history

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.payementclone.data.repository.ApiTransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel : ViewModel() {

    private val repository =
        ApiTransactionRepository()

    val uiState =
        mutableStateOf(
            TransactionUiState()
        )

    init {

        fetchTransactions()
    }

    fun fetchTransactions() {

        viewModelScope.launch {

            uiState.value =
                uiState.value.copy(
                    isLoading = true
                )

            try {

                val response =
                    repository.getTransactions()

                if (
                    response.isSuccessful &&
                    response.body() != null
                ) {

                    val data =
                        response.body()!!.data

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            transactions =
                                data ?: emptyList()
                        )

                } else {

                    uiState.value =
                        uiState.value.copy(
                            isLoading = false,
                            error =
                                "Failed to load transactions"
                        )
                }

            } catch (e: Exception) {

                uiState.value =
                    uiState.value.copy(
                        isLoading = false,
                        error =
                            e.message ?: "Unknown Error"
                    )
            }
        }
    }
}