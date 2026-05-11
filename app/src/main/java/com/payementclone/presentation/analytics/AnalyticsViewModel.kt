package com.payementclone.presentation.analytics

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.payementclone.data.repository.AnalyticsRepository
import com.payementclone.domain.model.AnalyticsData

class AnalyticsViewModel :
    ViewModel() {

    private val repository =
        AnalyticsRepository()

    val analytics =
        mutableStateOf(
            repository.getAnalytics()
        )
}