package com.payementclone.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment

@Composable
fun HomeScreen(
    navController: NavController? = null
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(16.dp)
    ) {

        Text(
            text = "Payement",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text("Wallet Balance")

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "₹ 12,450",
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(
                onClick = {
                    navController?.navigate("send_money")
                },
                modifier = Modifier.weight(1f)
            ) {

                Text("Send Money")
            }

            Button(
                onClick = {
                    navController?.navigate("receive_money")
                },
                modifier = Modifier.weight(1f)
            ) {

                Text("Receive")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))



        LazyVerticalGrid(
            columns = GridCells.Fixed(2)
        ) {

            items(6) {

                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .height(120.dp)
                ) {

                    Box(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Text(
                            text = "Feature",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}