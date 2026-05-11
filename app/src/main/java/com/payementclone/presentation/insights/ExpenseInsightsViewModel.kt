package com.payementclone.presentation.insights

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.payementclone.data.repository.ExpenseInsightRepository

class ExpenseInsightsViewModel :
    ViewModel() {

    private val repository =
        ExpenseInsightRepository()

    val insights =
        mutableStateOf(
            repository.getExpenseInsights()
        )
}