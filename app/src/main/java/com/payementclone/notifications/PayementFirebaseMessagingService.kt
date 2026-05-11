package com.payementclone.notifications

import android.app.NotificationManager
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.payementclone.R

class PayementFirebaseMessagingService :
    FirebaseMessagingService() {

    override fun onNewToken(
        token: String
    ) {

        super.onNewToken(token)

        println(
            "FCM TOKEN: $token"
        )
    }

    override fun onMessageReceived(
        message: RemoteMessage
    ) {

        super.onMessageReceived(message)

        val title =
            message.notification?.title
                ?: "Payement"

        val body =
            message.notification?.body
                ?: "New Notification"

        val notification =

            NotificationCompat.Builder(
                this,
                NotificationHelper.CHANNEL_ID
            )

                .setSmallIcon(
                    R.mipmap.ic_launcher
                )

                .setContentTitle(title)

                .setContentText(body)

                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )

                .setAutoCancel(true)

                .build()

        val manager =
            getSystemService(
                NotificationManager::class.java
            )

        manager.notify(
            System.currentTimeMillis().toInt(),
            notification
        )
    }
}