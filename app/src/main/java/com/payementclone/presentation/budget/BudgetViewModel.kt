package com.payementclone.presentation.budget

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.payementclone.data.repository.BudgetRepository

class BudgetViewModel :
    ViewModel() {

    private val repository =
        BudgetRepository()

    val budgets =
        mutableStateOf(
            repository.getBudgets()
        )
}