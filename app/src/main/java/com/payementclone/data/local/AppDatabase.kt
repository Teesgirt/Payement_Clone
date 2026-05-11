package com.payementclone.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.payementclone.data.local.dao.PendingTransactionDao
import com.payementclone.data.local.dao.TransactionDao
import com.payementclone.data.local.dao.WalletDao
import com.payementclone.data.local.entity.PendingTransactionEntity
import com.payementclone.data.local.entity.TransactionEntity
import com.payementclone.data.local.entity.WalletEntity

@Database(
    entities = [

        TransactionEntity::class,

        WalletEntity::class,

        PendingTransactionEntity::class
    ],

    version = 2,

    exportSchema = false
)
abstract class AppDatabase :
    RoomDatabase() {

    abstract fun transactionDao():
            TransactionDao

    abstract fun walletDao():
            WalletDao

    abstract fun pendingTransactionDao():
            PendingTransactionDao
}