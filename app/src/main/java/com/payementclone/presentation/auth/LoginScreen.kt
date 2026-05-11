package com.payementclone.presentation.auth

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.payementclone.presentation.auth.viewmodel.AuthViewModel
import com.payementclone.data.local.TokenManager
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel = viewModel()
) {

    val context = LocalContext.current

    val scope =
        rememberCoroutineScope()

    var mobile by remember {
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

            scope.launch {

                TokenManager(context)
                    .saveToken(
                        "dummy_jwt_token"
                    )
            }

            if (uiState.message == "OTP Sent") {

                navController.navigate("otp")

            } else if (
                uiState.message == "OTP Verified"
            ) {

                navController.navigate("home")
            }

            viewModel.resetState()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Spacer(
            modifier = Modifier.height(100.dp)
        )

        Text(
            text = "Login",
            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        OutlinedTextField(
            value = mobile,

            onValueChange = {
                mobile = it
            },

            label = {
                Text("Mobile Number")
            },

            modifier =
                Modifier.fillMaxWidth()
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Button(

            onClick = {

                viewModel.sendOtp(
                    phone = "+91$mobile",
                    activity = context as Activity
                )
            },

            modifier =
                Modifier.fillMaxWidth()
        ) {

            if (uiState.isLoading) {

                CircularProgressIndicator()

            } else {

                Text("Send OTP")
            }
        }

        if (uiState.error.isNotEmpty()) {

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = uiState.error
            )
        }
    }
}