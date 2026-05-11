package com.payementclone.theme

import android.content.Context

class ThemePreference(
    context: Context
) {

    private val preferences =

        context.getSharedPreferences(
            "theme_prefs",
            Context.MODE_PRIVATE
        )

    fun saveDarkMode(
        enabled: Boolean
    ) {

        preferences.edit()
            .putBoolean(
                "dark_mode",
                enabled
            )
            .apply()
    }

    fun isDarkMode(): Boolean {

        return preferences.getBoolean(
            "dark_mode",
            false
        )
    }
}