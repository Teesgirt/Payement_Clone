package com.payementclone.data.local

import android.content.Context

class SessionManager(
    context: Context
) {

    private val tokenManager =
        TokenManager(context)

    fun isLoggedIn(): Boolean {

        return !tokenManager
            .getToken()
            .isNullOrEmpty()
    }

    fun logout() {

        tokenManager.clearToken()
    }
}