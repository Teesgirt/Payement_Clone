package com.payementclone.data.repository

import com.payementclone.domain.model.Budget

class BudgetRepository {

    fun getBudgets():
            List<Budget> {

        return listOf(

            Budget(
                category = "Food",
                monthlyLimit = 10000f,
                spent = 6500f
            ),

            Budget(
                category = "Shopping",
                monthlyLimit = 7000f,
                spent = 4200f
            ),

            Budget(
                category = "Travel",
                monthlyLimit = 5000f,
                spent = 3000f
            ),

            Budget(
                category = "Bills",
                monthlyLimit = 8000f,
                spent = 5200f
            )
        )
    }
}