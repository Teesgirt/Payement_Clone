package com.payementclone.presentation.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.payementclone.presentation.history.TransactionHistoryScreen
import com.payementclone.presentation.home.HomeScreen
import com.payementclone.presentation.profile.ProfileScreen
import com.payementclone.presentation.qr.QRScannerScreen
import com.payementclone.presentation.wallet.WalletScreen
import com.payementclone.presentation.sendmoney.SendMoneyScreen
import com.payementclone.presentation.receivemoney.ReceiveMoneyScreen
import com.payementclone.presentation.sendmoney.PaymentConfirmationScreen
import com.payementclone.presentation.security.BiometricAuthScreen
import com.payementclone.presentation.qr.QrPaymentScreen
import com.payementclone.presentation.analytics.AnalyticsScreen
import com.payementclone.presentation.insights.ExpenseInsightsScreen
import com.payementclone.presentation.budget.SmartBudgetScreen

@Composable
fun MainBottomNavigation() {

    val navController = rememberNavController()

    Scaffold(

        bottomBar = {
            BottomNavigationBar(navController)
        }

    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "home_main",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable("send_money") {
                SendMoneyScreen(navController)
            }

            composable("receive_money") {
                ReceiveMoneyScreen()
            }
            composable(

                route = "home_main",

                enterTransition = {
                    slideIntoContainer(
                        AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(300)
                    )
                },

                exitTransition = {
                    slideOutOfContainer(
                        AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(300)
                    )
                }

            ) {

                HomeScreen(navController)
            }

            composable("wallet") {
                WalletScreen()
            }

            composable("smart_budget") {

                SmartBudgetScreen()
            }

            composable("qr") {
                QRScannerScreen()
            }

            composable("history") {
                TransactionHistoryScreen()
            }

            composable("profile") {
                ProfileScreen(navController)
            }

            composable("expense_insights") {

                ExpenseInsightsScreen()
            }

            composable("analytics") {

                AnalyticsScreen()
            }

            composable("biometric_auth") {

                BiometricAuthScreen(
                    navController
                )
            }

            composable("qr_payment") {

                QrPaymentScreen(
                    navController
                )
            }

            composable(

                route =
                    "payment_confirmation/" +
                            "{receiverId}/" +
                            "{amount}/" +
                            "{note}"

            ) { backStackEntry ->

                PaymentConfirmationScreen(

                    navController = navController,

                    receiverId =
                        backStackEntry
                            .arguments
                            ?.getString("receiverId")
                            ?: "",

                    amount =
                        backStackEntry
                            .arguments
                            ?.getString("amount")
                            ?: "",

                    note =
                        backStackEntry
                            .arguments
                            ?.getString("note")
                            ?: ""
                )
            }
        }
    }
}