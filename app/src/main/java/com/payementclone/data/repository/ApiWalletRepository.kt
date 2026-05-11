package com.payementclone.data.repository

import com.payementclone.data.remote.RetrofitClient

class ApiWalletRepository {

    suspend fun getWalletBalance() =

        RetrofitClient
            .apiService
            .getWalletBalance()
}