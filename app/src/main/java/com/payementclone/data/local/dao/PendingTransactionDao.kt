package com.payementclone.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.payementclone.data.local.entity.PendingTransactionEntity

@Dao
interface PendingTransactionDao {

    @Insert(
        onConflict =
            OnConflictStrategy.REPLACE
    )
    suspend fun insertTransaction(

        transaction:
        PendingTransactionEntity
    )

    @Query(
        "SELECT * FROM pending_transactions WHERE synced = 0"
    )
    suspend fun getPendingTransactions():
            List<PendingTransactionEntity>

    @Query(
        "UPDATE pending_transactions SET synced = 1 WHERE localId = :id"
    )
    suspend fun markAsSynced(
        id: Int
    )
}