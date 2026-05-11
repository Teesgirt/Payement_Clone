package com.payementclone.domain.model

data class AnalyticsData(

    val totalSpent: Float,

    val totalReceived: Float,

    val monthlyTransactions: Int,

    val weeklySpending:
    List<Float>
)