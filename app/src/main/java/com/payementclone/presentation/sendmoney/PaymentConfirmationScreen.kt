package com.payementclone.presentation.sendmoney

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.payementclone.domain.model.Receipt
import com.payementclone.receipt.ReceiptGenerator
import com.payementclone.receipt.ReceiptShare
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun PaymentConfirmationScreen(

    navController: NavController,

    receiverId: String,

    amount: String,

    note: String
) {

    val context =
        LocalContext.current

    var paymentSuccess by remember {
        mutableStateOf(false)
    }

    var processing by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Confirm Payment",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(28.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier =
                    Modifier.padding(24.dp)
            ) {

                Row(
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Card(
                        shape = CircleShape
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.Person,

                            contentDescription = null,

                            tint = Color(0xFF00AEEF),

                            modifier =
                                Modifier
                                    .padding(20.dp)
                                    .size(40.dp)
                        )
                    }

                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )

                    Column {

                        Text(
                            text =
                                "Receiver"
                        )

                        Text(
                            text =
                                receiverId
                        )
                    }
                }

                Spacer(
                    modifier =
                        Modifier.height(28.dp)
                )

                Divider()

                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )

                Row(
                    modifier =
                        Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text("Amount")

                    Text("₹ $amount")
                }

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Row(
                    modifier =
                        Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text("Processing Fee")

                    Text("₹ 0")
                }

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Row(
                    modifier =
                        Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.SpaceBetween
                ) {

                    Text("Note")

                    Text(note.ifEmpty { "-" })
                }

                Spacer(
                    modifier =
                        Modifier.height(32.dp)
                )

                if (!paymentSuccess) {

                    Button(

                        onClick = {

                            processing = true

                        },

                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(56.dp),

                        shape =
                            RoundedCornerShape(18.dp),

                        colors =
                            ButtonDefaults.buttonColors(
                                containerColor =
                                    Color(0xFF00AEEF)
                            )
                    ) {

                        if (processing) {

                            CircularProgressIndicator(
                                color = Color.White
                            )

                            LaunchedEffect(Unit) {

                                delay(2500)

                                processing = false

                                paymentSuccess = true
                            }

                        } else {

                            Text(
                                text =
                                    "Confirm Payment"
                            )
                        }
                    }

                } else {

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.CheckCircle,

                            contentDescription = null,

                            tint = Color.Green,

                            modifier =
                                Modifier.size(80.dp)
                        )

                        Spacer(
                            modifier =
                                Modifier.height(16.dp)
                        )

                        Text(
                            text =
                                "Payment Successful",

                            style =
                                MaterialTheme
                                    .typography
                                    .headlineSmall
                        )

                        Spacer(
                            modifier =
                                Modifier.height(20.dp)
                        )

                        Button(

                            onClick = {

                                navController.navigate(
                                    "history"
                                )
                            },

                            modifier =
                                Modifier.fillMaxWidth()
                        ) {

                            Text(
                                text =
                                    "View Transactions"
                            )
                        }

                        Spacer(
                            modifier =
                                Modifier.height(12.dp)
                        )

                        Button(

                            onClick = {

                                val receipt = Receipt(

                                    transactionId =
                                        "TXN${System.currentTimeMillis()}",

                                    sender = "USER1",

                                    receiver = receiverId,

                                    amount = amount,

                                    note = note,

                                    date =

                                        SimpleDateFormat(

                                            "dd MMM yyyy hh:mm a",

                                            Locale.getDefault()
                                        ).format(Date()),

                                    status = "SUCCESS"
                                )

                                val file =

                                    ReceiptGenerator
                                        .generateReceipt(

                                            context,

                                            receipt
                                        )

                                ReceiptShare.shareReceipt(

                                    context,

                                    file
                                )
                            },

                            modifier =
                                Modifier.fillMaxWidth()
                        ) {

                            Text(
                                text =
                                    "Share Receipt"
                            )
                        }
                    }
                }
            }
        }
    }
}