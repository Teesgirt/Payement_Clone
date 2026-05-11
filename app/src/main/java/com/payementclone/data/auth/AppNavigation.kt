package com.payementclone.data.auth

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.payementclone.presentation.auth.LoginScreen
import com.payementclone.presentation.auth.OtpVerificationScreen
import com.payementclone.presentation.home.HomeScreen
import com.payementclone.presentation.onboarding.OnboardingScreen
import com.payementclone.presentation.splash.SplashScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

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
            LoginScreen(navController)
        }

        composable("otp") {
            OtpVerificationScreen(navController)
        }

        composable("home") {
            HomeScreen()
        }
    }
}