package com.payementclone.presentation.settings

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
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.payementclone.theme.ThemeViewModel

@Composable
fun SettingsScreen() {

    val themeViewModel:
            ThemeViewModel =
        viewModel()

    val darkMode by
    themeViewModel
        .isDarkMode

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme
                    .colorScheme
                    .background
            )
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Top
    ) {

        Text(
            text = "Settings",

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
                    Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Dark Mode"
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Switch(

                    checked = darkMode,

                    onCheckedChange = {

                        themeViewModel
                            .toggleTheme()
                    }
                )
            }
        }
    }
}