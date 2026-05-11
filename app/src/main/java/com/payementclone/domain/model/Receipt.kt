package com.payementclone.domain.model

data class Receipt(

    val transactionId: String,

    val sender: String,

    val receiver: String,

    val amount: String,

    val note: String,

    val date: String,

    val status: String
)