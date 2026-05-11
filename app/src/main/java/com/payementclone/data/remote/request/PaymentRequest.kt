package com.payementclone.data.remote.request

data class PaymentRequest(

    val senderId: String,

    val receiverId: String,

    val encryptedAmount: String,

    val encryptedNote: String
)