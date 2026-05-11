package com.payementclone.presentation.history

import com.payementclone.data.remote.response.TransactionResponse

data class TransactionUiState(

    val isLoading: Boolean = false,

    val transactions:
    List<TransactionResponse> = emptyList(),

    val error: String = ""
)