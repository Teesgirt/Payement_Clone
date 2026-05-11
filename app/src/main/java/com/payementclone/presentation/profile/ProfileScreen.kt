package com.payementclone.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.payementclone.data.local.SessionManager

@Composable
fun ProfileScreen(
    navController: NavController
) {

    val sessionManager =
        SessionManager(
            navController.context
        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Top
    ) {

        Text(
            text = "Profile",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

        Card(
            shape =
                RoundedCornerShape(24.dp),

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Column(
                modifier =
                    Modifier.padding(24.dp)
            ) {

                Text(
                    text = "Shobhit Kumar"
                )

                Spacer(
                    modifier =
                        Modifier.height(8.dp)
                )

                Text(
                    text =
                        "+91 9999999999"
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(24.dp)
        )

        Button(

            onClick = {

                sessionManager.logout()

                navController.navigate(
                    "login"
                ) {

                    popUpTo(0)
                }
            },

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text("Logout")
        }
    }
}