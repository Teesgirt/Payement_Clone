package com.payementclone.data.remote

import com.payementclone.data.remote.request.AuthRequest
import com.payementclone.data.remote.request.PaymentRequest
import com.payementclone.data.remote.response.TransactionResponse
import com.payementclone.data.remote.response.WalletResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @POST("api/auth/login")
    suspend fun login(

        @Body request: AuthRequest

    ): Response<BaseResponse<String>>

    @GET("api/wallet/balance")
    suspend fun getWalletBalance():
            Response<BaseResponse<WalletResponse>>

    @POST("api/wallet/send-money")
    suspend fun sendMoney(

        @Body request: PaymentRequest

    ): Response<BaseResponse<String>>

    @GET("api/transactions")
    suspend fun getTransactions():
            Response<BaseResponse<List<TransactionResponse>>>
}