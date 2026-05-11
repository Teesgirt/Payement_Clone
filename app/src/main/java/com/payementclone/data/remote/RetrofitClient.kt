package com.payementclone.data.remote

import android.content.Context
import com.payementclone.data.local.TokenManager
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    private var _apiService: ApiService? = null

    val apiService: ApiService
        get() = _apiService ?: throw IllegalStateException("RetrofitClient must be initialized in Application class")

    fun init(context: Context) {
        if (_apiService == null) {
            _apiService = create(context)
        }
    }

    fun create(
        context: Context
    ): ApiService {

        val tokenManager =
            TokenManager(context)

        val authInterceptor =

            AuthInterceptor {

                tokenManager.getToken()
            }

        val loggingInterceptor =
            HttpLoggingInterceptor().apply {

                level =
                    HttpLoggingInterceptor.Level.BODY
            }

        val okHttpClient =
            OkHttpClient.Builder()

                .addInterceptor(
                    authInterceptor
                )

                .addInterceptor(
                    loggingInterceptor
                )

                .connectTimeout(
                    30,
                    TimeUnit.SECONDS
                )

                .readTimeout(
                    30,
                    TimeUnit.SECONDS
                )

                .build()

        return Retrofit.Builder()

            .baseUrl(
                ApiConstants.BASE_URL
            )

            .client(okHttpClient)

            .addConverterFactory(
                GsonConverterFactory.create()
            )

            .build()

            .create(ApiService::class.java)
    }
}