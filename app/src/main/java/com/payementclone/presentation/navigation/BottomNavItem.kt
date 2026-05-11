package com.payementclone.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {

    data object Home : BottomNavItem(
        route = "home_main",
        title = "Home",
        icon = Icons.Default.Home
    )

    data object Wallet : BottomNavItem(
        route = "wallet",
        title = "Wallet",
        icon = Icons.Default.Wallet
    )

    data object QR : BottomNavItem(
        route = "qr",
        title = "QR",
        icon = Icons.Default.QrCodeScanner
    )

    data object History : BottomNavItem(
        route = "history",
        title = "History",
        icon = Icons.Default.History
    )

    data object Profile : BottomNavItem(
        route = "profile",
        title = "Profile",
        icon = Icons.Default.AccountCircle
    )
}