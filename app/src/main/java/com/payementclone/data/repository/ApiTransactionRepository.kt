package com.payementclone.data.repository

import com.payementclone.data.remote.RetrofitClient
import com.payementclone.data.remote.request.PaymentRequest

class ApiTransactionRepository {

    suspend fun sendMoney(
        request: PaymentRequest
    ) =

        RetrofitClient
            .apiService
            .sendMoney(request)

    suspend fun getTransactions() =

        RetrofitClient
            .apiService
            .getTransactions()
}