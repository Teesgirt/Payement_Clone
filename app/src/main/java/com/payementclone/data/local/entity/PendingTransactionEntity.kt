package com.payementclone.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pending_transactions")
data class PendingTransactionEntity(

    @PrimaryKey(autoGenerate = true)
    val localId: Int = 0,

    val senderId: String,

    val receiverId: String,

    val amount: Double,

    val note: String,

    val synced: Boolean = false
)