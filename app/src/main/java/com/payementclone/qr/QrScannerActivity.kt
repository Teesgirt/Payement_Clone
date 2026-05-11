package com.payementclone.qr

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import com.google.zxing.integration.android.IntentIntegrator

class QrScannerActivity :
    ComponentActivity() {

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        startScanner()
    }

    private fun startScanner() {

        val integrator =
            IntentIntegrator(this)

        integrator.setPrompt(
            "Scan QR Code"
        )

        integrator.setBeepEnabled(true)

        integrator.setOrientationLocked(false)

        integrator.initiateScan()
    }

    override fun onActivityResult(

        requestCode: Int,

        resultCode: Int,

        data: Intent?
    ) {

        val result =

            IntentIntegrator
                .parseActivityResult(

                    requestCode,

                    resultCode,

                    data
                )

        if (
            result != null &&
            result.contents != null
        ) {

            val intent = Intent()

            intent.putExtra(
                "qr_data",
                result.contents
            )

            setResult(RESULT_OK, intent)

            finish()

        } else {

            super.onActivityResult(
                requestCode,
                resultCode,
                data
            )
        }
    }
}