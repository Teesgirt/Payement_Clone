package com.payementclone.sync

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object SyncScheduler {

    fun scheduleSync(
        context: Context
    ) {

        val request =

            PeriodicWorkRequestBuilder<TransactionSyncWorker>(

                15,
        TimeUnit.MINUTES
        )

        .build()

        WorkManager
            .getInstance(context)

            .enqueueUniquePeriodicWork(

                "transaction_sync",

                ExistingPeriodicWorkPolicy.KEEP,

                request
            )
    }
}