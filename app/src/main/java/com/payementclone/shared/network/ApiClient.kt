package com.payementclone.shared.network

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

object ApiClient {

    private const val BASE_URL =

        "http://192.168.1.16:5000/api"

    val client =
        HttpClient()

    suspend fun getTransactions():
            List<String> {

        return client.get(

            "$BASE_URL/transactions"

        ).body()
    }
}