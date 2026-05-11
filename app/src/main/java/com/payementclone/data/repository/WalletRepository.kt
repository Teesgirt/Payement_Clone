package com.payementclone.data.repository

import com.payementclone.data.local.dao.WalletDao
import com.payementclone.data.local.entity.WalletEntity
import kotlinx.coroutines.flow.Flow

class WalletRepository(
    private val walletDao: WalletDao
) {

    suspend fun insertWallet(
        wallet: WalletEntity
    ) {

        walletDao.insertWallet(wallet)
    }

    fun getWallet():
            Flow<WalletEntity?> {

        return walletDao.getWallet()
    }
}