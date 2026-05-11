package com.payementclone.presentation.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun SplashScreen(
    navController: NavController
) {

    val viewModel:
            SplashViewModel =
        viewModel()

    val startDestination by
    viewModel
        .startDestination
        .collectAsState()

    LaunchedEffect(Unit) {

        viewModel.checkLoginState(
            navController.context
        )
    }

    LaunchedEffect(startDestination) {

        if (
            startDestination == "home" ||
            startDestination == "login"
        ) {

            navController.navigate(
                startDestination
            ) {

                popUpTo("splash") {
                    inclusive = true
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFF00AEEF)
            ),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = "Payement",

            style =
                MaterialTheme
                    .typography
                    .headlineLarge,

            color = Color.White
        )
    }
}