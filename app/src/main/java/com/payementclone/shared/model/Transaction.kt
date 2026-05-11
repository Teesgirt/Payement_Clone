package com.payementclone.shared.model

import kotlinx.serialization.Serializable

@Serializable
data class Transaction(

    val id: String,

    val receiverId: String,

    val amount: Double,

    val note: String
)