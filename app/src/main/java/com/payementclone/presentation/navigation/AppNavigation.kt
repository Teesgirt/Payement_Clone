package com.payementclone.presentation.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.payementclone.presentation.auth.LoginScreen
import com.payementclone.presentation.splash.SplashScreen
import com.payementclone.presentation.onboarding.OnboardingScreen

import com.payementclone.presentation.auth.OtpVerificationScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import com.payementclone.presentation.auth.viewmodel.AuthViewModel

@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("onboarding") {
            OnboardingScreen(navController)
        }

        composable("login") {
            LoginScreen(navController, authViewModel)
        }

        composable("otp") {
            OtpVerificationScreen(navController, authViewModel)
        }

        composable("home") {
            MainBottomNavigation()
        }
    }
}