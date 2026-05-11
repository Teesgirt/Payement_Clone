package com.payementclone.presentation.shared

data class AuthUiState(

    val isLoading: Boolean = false,

    val isSuccess: Boolean = false,

    val message: String = "",

    val error: String = ""
)