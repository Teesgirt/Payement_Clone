package com.payementclone.presentation.security

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.fragment.app.FragmentActivity
import androidx.navigation.NavController
import com.payementclone.security.BiometricHelper

@Composable
fun BiometricAuthScreen(
    navController: NavController
) {

    val context = LocalContext.current

    val biometricHelper =
        BiometricHelper(
            context as FragmentActivity
        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text =
                "Biometric Authentication",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Button(

            onClick = {

                if (
                    biometricHelper
                        .isBiometricAvailable()
                ) {

                    biometricHelper
                        .showBiometricPrompt(

                            title =
                                "Secure Login",

                            subtitle =
                                "Authenticate to continue",

                            onSuccess = {

                                Toast.makeText(
                                    context,
                                    "Authentication Successful",
                                    Toast.LENGTH_SHORT
                                ).show()

                                navController.navigate(
                                    "home"
                                )
                            },

                            onError = { error ->

                                Toast.makeText(
                                    context,
                                    error,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        )

                } else {

                    Toast.makeText(
                        context,
                        "Biometric Not Available",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

        ) {

            Text(
                text =
                    "Authenticate"
            )
        }
    }
}