package com.payementclone.theme

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel

class ThemeViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val themePreference =
        ThemePreference(application)

    val isDarkMode =
        mutableStateOf(
            themePreference.isDarkMode()
        )

    fun toggleTheme() {

        isDarkMode.value =
            !isDarkMode.value

        themePreference.saveDarkMode(
            isDarkMode.value
        )
    }
}