package com.payementclone.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.payementclone.data.local.entity.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WalletDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWallet(
        wallet: WalletEntity
    )

    @Query("SELECT * FROM wallet LIMIT 1")
    fun getWallet(): Flow<WalletEntity?>

    @Query("DELETE FROM wallet")
    suspend fun clearWallet()
}