package com.payementclone.data.repository

import com.payementclone.domain.model.ExpenseInsight

class ExpenseInsightRepository {

    fun getExpenseInsights():
            List<ExpenseInsight> {

        return listOf(

            ExpenseInsight(
                category = "Food",
                amount = 6500f,
                percentage = 32f
            ),

            ExpenseInsight(
                category = "Shopping",
                amount = 4200f,
                percentage = 21f
            ),

            ExpenseInsight(
                category = "Travel",
                amount = 3000f,
                percentage = 15f
            ),

            ExpenseInsight(
                category = "Bills",
                amount = 5200f,
                percentage = 26f
            ),

            ExpenseInsight(
                category = "Entertainment",
                amount = 1100f,
                percentage = 6f
            )
        )
    }
}