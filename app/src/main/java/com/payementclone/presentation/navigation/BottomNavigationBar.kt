package com.payementclone.presentation.navigation

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Wallet
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavigationBar(
    navController: NavHostController
) {

    val items = listOf(

        AnimatedBottomNavItem(
            route = "home_main",
            title = "Home",
            icon = Icons.Default.Home
        ),

        AnimatedBottomNavItem(
            route = "wallet",
            title = "Wallet",
            icon = Icons.Default.Wallet
        ),

        AnimatedBottomNavItem(
            route = "qr",
            title = "QR",
            icon = Icons.Default.QrCodeScanner
        ),

        AnimatedBottomNavItem(
            route = "history",
            title = "History",
            icon = Icons.Default.History
        ),

        AnimatedBottomNavItem(
            route = "profile",
            title = "Profile",
            icon = Icons.Default.AccountCircle
        )
    )

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    NavigationBar(
        modifier = Modifier
            .height(80.dp)
            .background(Color.White),

        tonalElevation = 10.dp
    ) {

        items.forEach { item ->

            val selected = currentRoute == item.route

            val scale by animateFloatAsState(
                targetValue = if (selected) 1.15f else 1f,
                label = ""
            )

            val iconColor by animateColorAsState(
                targetValue = if (selected)
                    Color(0xFF00AEEF)
                else
                    Color.Gray,

                label = ""
            )

            NavigationBarItem(

                selected = selected,

                onClick = {

                    navController.navigate(item.route) {

                        popUpTo(navController.graph.startDestinationId)

                        launchSingleTop = true
                    }
                },

                icon = {

                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.title,

                        tint = iconColor,

                        modifier = Modifier.scale(scale)
                    )
                },

                label = {

                    Text(
                        text = item.title,
                        color = iconColor
                    )
                },

                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0x2200AEEF)
                ),

                modifier = Modifier
                    .padding(4.dp)
            )
        }
    }
}