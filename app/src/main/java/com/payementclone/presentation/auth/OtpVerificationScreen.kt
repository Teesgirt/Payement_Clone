package com.payementclone.presentation.auth

import android.widget.Toast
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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.payementclone.presentation.auth.viewmodel.AuthViewModel

@Composable
fun OtpVerificationScreen(
    navController: NavController,
    viewModel: AuthViewModel = viewModel()
) {

    val context = LocalContext.current

    var otp by remember {
        mutableStateOf("")
    }

    val uiState = viewModel.uiState.value

    LaunchedEffect(uiState.isSuccess) {

        if (uiState.isSuccess) {

            Toast.makeText(
                context,
                uiState.message,
                Toast.LENGTH_SHORT
            ).show()

            navController.navigate("home")

            viewModel.resetState()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(24.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Verify OTP",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = otp,

            onValueChange = {
                otp = it
            },

            label = {
                Text("Enter OTP")
            },

            modifier = Modifier.fillMaxWidth(),

            shape = RoundedCornerShape(18.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(

            onClick = {

                if (otp.isNotEmpty() && otp.length == 6) {

                    viewModel.verifyOtp(
                        otp = otp
                    )

                } else {

                    Toast.makeText(
                        context,
                        "Please enter 6 digit OTP",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },

            modifier = Modifier.fillMaxWidth()
        ) {

            if (uiState.isLoading) {

                CircularProgressIndicator()

            } else {

                Text("Verify OTP")
            }
        }

        if (uiState.error.isNotEmpty()) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = uiState.error
            )
        }
    }
}