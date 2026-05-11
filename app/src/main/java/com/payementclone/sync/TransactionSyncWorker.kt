package com.payementclone.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.payementclone.data.local.DatabaseProvider
import com.payementclone.data.repository.ApiTransactionRepository
import com.payementclone.security.SecurePaymentBuilder

class TransactionSyncWorker(

    context: Context,

    params: WorkerParameters

) : CoroutineWorker(
    context,
    params
) {

    override suspend fun doWork():
            Result {

        return try {

            val database =
                DatabaseProvider
                    .getDatabase(
                        applicationContext
                    )

            val dao =
                database
                    .pendingTransactionDao()

            val pendingTransactions =
                dao.getPendingTransactions()

            val repository =
                ApiTransactionRepository()

            pendingTransactions.forEach {

                val response =
                    repository.sendMoney(

                        SecurePaymentBuilder.buildSecureRequest(

                            senderId =
                                it.senderId,

                            receiverId =
                                it.receiverId,

                            amount = it.amount.toString(),

                            note = it.note
                        )
                    )

                if (response.isSuccessful) {

                    dao.markAsSynced(
                        it.localId
                    )
                }
            }

            Result.success()

        } catch (e: Exception) {

            Result.retry()
        }
    }
}