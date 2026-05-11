package com.payementclone.domain.repository

import android.app.Activity
import com.payementclone.data.auth.AuthState

interface AuthRepository {

    fun sendOtp(
        phone: String,
        activity: Activity,
        onResult: (AuthState) -> Unit
    )

    fun verifyOtp(
        otp: String,
        onResult: (AuthState) -> Unit
    )
}