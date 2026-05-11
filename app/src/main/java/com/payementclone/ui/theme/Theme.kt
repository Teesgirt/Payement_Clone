package com.payementclone.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColors =

    darkColorScheme(

        primary = BluePrimary,

        secondary = BlueSecondary,

        background = DarkBackground,

        surface = DarkCard
    )

private val LightColors =

    lightColorScheme(

        primary = BluePrimary,

        secondary = BlueSecondary,

        background = LightBackground,

        surface = LightCard
    )

@Composable
fun PayementCloneTheme(

    darkTheme: Boolean =
        isSystemInDarkTheme(),

    content: @Composable () -> Unit
) {

    val colors =

        if (darkTheme) {

            DarkColors

        } else {

            LightColors
        }

    MaterialTheme(

        colorScheme = colors,

        typography = Typography,

        content = content
    )
}