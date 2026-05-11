package com.payementclone.presentation.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TransactionHistoryScreen() {

    val viewModel:
            TransactionViewModel =
        viewModel()

    val uiState by viewModel.uiState

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
    ) {

        Text(
            text = "Transaction History",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium,

            modifier =
                Modifier.padding(20.dp)
        )

        if (uiState.isLoading) {

            Column(
                modifier =
                    Modifier.fillMaxSize(),

                verticalArrangement =
                    Arrangement.Center
            ) {

                CircularProgressIndicator()
            }

        } else {

            LazyColumn(
                modifier =
                    Modifier.fillMaxSize(),

                contentPadding =
                    PaddingValues(16.dp),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(
                    uiState.transactions
                ) { transaction ->

                    Card(
                        shape =
                            RoundedCornerShape(20.dp),

                        modifier =
                            Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier =
                                Modifier.padding(20.dp)
                        ) {

                            Text(
                                text =
                                    "₹ ${transaction.amount}",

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
                                    "To: ${transaction.receiverId}"
                            )

                            Spacer(
                                modifier =
                                    Modifier.height(4.dp)
                            )

                            Text(
                                text =
                                    transaction.note
                            )
                        }
                    }
                }
            }
        }

        if (uiState.error.isNotEmpty()) {

            Text(
                text = uiState.error,
                color = Color.Red,
                modifier =
                    Modifier.padding(16.dp)
            )
        }

        Button(
            onClick = {

                viewModel.fetchTransactions()
            },

            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
        ) {

            Text("Refresh Transactions")
        }
    }
}