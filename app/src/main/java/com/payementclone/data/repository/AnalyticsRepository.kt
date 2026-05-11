package com.payementclone.data.repository

import com.payementclone.domain.model.AnalyticsData

class AnalyticsRepository {

    fun getAnalytics():
            AnalyticsData {

        return AnalyticsData(

            totalSpent = 24500f,

            totalReceived = 18200f,

            monthlyTransactions = 54,

            weeklySpending = listOf(

                1200f,

                2400f,

                1800f,

                3000f,

                2600f,

                1500f,

                2200f
            )
        )
    }
}