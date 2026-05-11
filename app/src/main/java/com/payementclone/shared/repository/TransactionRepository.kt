package com.payementclone.shared.repository

import com.payementclone.shared.network.ApiClient

class TransactionRepository {

    suspend fun fetchTransactions():
            List<String> {

        return ApiClient
            .getTransactions()
    }
}