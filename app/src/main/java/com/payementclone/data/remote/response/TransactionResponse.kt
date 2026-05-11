package com.payementclone.data.remote.response

data class TransactionResponse(

    val id: String,

    val senderId: String,

    val receiverId: String,

    val amount: Double,

    val note: String,

    val timestamp: Long
)