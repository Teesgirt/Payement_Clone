package com.payementclone.domain.model

data class Budget(

    val category: String,

    val monthlyLimit: Float,

    val spent: Float
)