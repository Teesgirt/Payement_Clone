package com.payementclone.domain.model

data class Transaction(

    val id: String = "",

    val senderId: String = "",

    val receiverId: String = "",

    val amount: Double = 0.0,

    val note: String = "",

    val timestamp: Long = System.currentTimeMillis()
)