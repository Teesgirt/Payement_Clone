package com.payementclone.presentation.qr

import android.app.Activity
import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.payementclone.qr.QrParser
import com.payementclone.qr.QrScannerActivity

@Composable
fun QrPaymentScreen(
    navController: NavController
) {

    var qrResult by remember {
        mutableStateOf("")
    }

    val launcher =

        rememberLauncherForActivityResult(

            contract =
                ActivityResultContracts
                    .StartActivityForResult()

        ) { result ->

            if (
                result.resultCode ==
                Activity.RESULT_OK
            ) {

                val data =
                    result.data
                        ?.getStringExtra(
                            "qr_data"
                        ) ?: ""

                qrResult = data

                val parsed =
                    QrParser.parse(data)

                navController.navigate(

                    "payment_confirmation/" +
                            "${parsed.receiverId}/" +
                            "${parsed.amount}/" +
                            "QR Payment"
                )
            }
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(20.dp),

        verticalArrangement =
            Arrangement.Center,

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text =
                "QR Payment",

            style =
                MaterialTheme
                    .typography
                    .headlineMedium
        )

        Button(

            onClick = {

                launcher.launch(

                    Intent(
                        navController.context,
                        QrScannerActivity::class.java
                    )
                )
            },

            modifier =
                Modifier.fillMaxWidth()
        ) {

            Text(
                text =
                    "Scan QR Code"
            )
        }

        if (qrResult.isNotEmpty()) {

            Text(
                text =
                    "Scanned: $qrResult",

                modifier =
                    Modifier.padding(top = 20.dp)
            )
        }
    }
}