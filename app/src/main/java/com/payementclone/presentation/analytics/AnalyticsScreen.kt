package com.payementclone.presentation.analytics

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

@Composable
fun AnalyticsScreen() {

    val viewModel:
            AnalyticsViewModel =
        viewModel()

    val analytics by
    viewModel.analytics

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme
                    .colorScheme
                    .background
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Top
    ) {

        Text(
            text =
                "Analytics Dashboard",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Spacer(
            modifier =
                Modifier.height(20.dp)
        )

        Card(
            modifier =
                Modifier.fillMaxWidth()
        ) {

            Column(
                modifier =
                    Modifier.padding(20.dp)
            ) {

                Text(
                    text =
                        "Total Spent"
                )

                Text(
                    text =
                        "₹${analytics.totalSpent}",

                    style =
                        MaterialTheme
                            .typography
                            .headlineSmall
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(16.dp)
        )

        Card(
            modifier =
                Modifier.fillMaxWidth()
        ) {

            Column(
                modifier =
                    Modifier.padding(20.dp)
            ) {

                Text(
                    text =
                        "Total Received"
                )

                Text(
                    text =
                        "₹${analytics.totalReceived}",

                    style =
                        MaterialTheme
                            .typography
                            .headlineSmall
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(16.dp)
        )

        Card(
            modifier =
                Modifier.fillMaxWidth()
        ) {

            Column(
                modifier =
                    Modifier.padding(20.dp)
            ) {

                Text(
                    text =
                        "Monthly Transactions"
                )

                Text(
                    text =
                        analytics
                            .monthlyTransactions
                            .toString(),

                    style =
                        MaterialTheme
                            .typography
                            .headlineSmall
                )
            }
        }

        Spacer(
            modifier =
                Modifier.height(20.dp)
        )

        Text(
            text =
                "Weekly Spending",

            style =
                MaterialTheme
                    .typography
                    .titleLarge
        )

        Spacer(
            modifier =
                Modifier.height(16.dp)
        )

        AndroidView(

            factory = { context ->

                val chart =
                    BarChart(context)

                val entries =

                    analytics
                        .weeklySpending
                        .mapIndexed {

                                index,
                                value ->

                            BarEntry(
                                index.toFloat(),
                                value
                            )
                        }

                val dataSet =

                    BarDataSet(
                        entries,
                        "Spending"
                    )

                dataSet.color =
                    Color.BLUE

                chart.data =
                    BarData(dataSet)

                chart.description.isEnabled =
                    false

                chart.animateY(1000)

                chart
            },

            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(300.dp)
        )
    }
}