package com.payementclone.presentation.budget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SmartBudgetScreen() {

    val viewModel:
            BudgetViewModel =
        viewModel()

    val budgets by
    viewModel.budgets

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
            text =
                "Smart Budgeting",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Spacer(
            modifier =
                Modifier.height(20.dp)
        )

        LazyColumn {

            items(budgets) { budget ->

                val progress =
                    budget.spent /
                            budget.monthlyLimit

                val remaining =
                    budget.monthlyLimit -
                            budget.spent

                Card(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),

                    shape =
                        RoundedCornerShape(20.dp)
                ) {

                    Column(
                        modifier =
                            Modifier.padding(20.dp)
                    ) {

                        Text(
                            text =
                                budget.category,

                            style =
                                MaterialTheme
                                    .typography
                                    .titleLarge
                        )

                        Spacer(
                            modifier =
                                Modifier.height(8.dp)
                        )

                        Text(
                            text =
                                "Spent ₹${budget.spent} / ₹${budget.monthlyLimit}"
                        )

                        Spacer(
                            modifier =
                                Modifier.height(12.dp)
                        )

                        LinearProgressIndicator(

                            progress = {
                                progress
                            },

                            modifier =
                                Modifier.fillMaxWidth(),

                            color =

                                if (progress > 0.8f) {

                                    Color.Red

                                } else {

                                    MaterialTheme
                                        .colorScheme
                                        .primary
                                }
                        )

                        Spacer(
                            modifier =
                                Modifier.height(8.dp)
                        )

                        Text(
                            text =
                                "Remaining ₹$remaining"
                        )

                        if (progress > 0.8f) {

                            Spacer(
                                modifier =
                                    Modifier.height(8.dp)
                            )

                            Text(
                                text =
                                    "⚠ Budget Limit Near",

                                color = Color.Red
                            )
                        }
                    }
                }
            }
        }
    }
}