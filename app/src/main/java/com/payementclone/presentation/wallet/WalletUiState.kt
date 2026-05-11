package com.payementclone.presentation.wallet

data class WalletUiState(

    val isLoading: Boolean = false,

    val balance: Double = 0.0,

    val currency: String = "INR",

    val error: String = ""
)