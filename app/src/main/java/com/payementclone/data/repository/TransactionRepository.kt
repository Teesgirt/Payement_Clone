package com.payementclone.data.repository

import com.payementclone.data.local.dao.TransactionDao
import com.payementclone.data.local.entity.TransactionEntity
import kotlinx.coroutines.flow.Flow

class TransactionRepository(
    private val transactionDao: TransactionDao
) {

    suspend fun insertTransaction(
        transaction: TransactionEntity
    ) {

        transactionDao.insertTransaction(transaction)
    }

    fun getTransactions():
            Flow<List<TransactionEntity>> {

        return transactionDao.getTransactions()
    }
}