package com.payementclone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.payementclone.presentation.navigation.AppNavigation
import com.payementclone.ui.theme.PayementCloneTheme
import dagger.hilt.android.AndroidEntryPoint
import com.payementclone.notifications.NotificationHelper
import android.util.Log
import com.google.firebase.messaging.FirebaseMessaging
import com.payementclone.sync.SyncScheduler
import androidx.lifecycle.viewmodel.compose.viewModel
import com.payementclone.theme.ThemeViewModel

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val themeViewModel:
                    ThemeViewModel =
                viewModel()

            PayementCloneTheme(

                darkTheme =
                    themeViewModel
                        .isDarkMode
                        .value
            ) {

                AppNavigation()
            }
        }

        NotificationHelper
            .createNotificationChannel(this)

        FirebaseMessaging
            .getInstance()
            .token
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    Log.d(
                        "FCM_TOKEN",
                        it.result
                    )
                }
            }

        SyncScheduler.scheduleSync(this)


    }
}