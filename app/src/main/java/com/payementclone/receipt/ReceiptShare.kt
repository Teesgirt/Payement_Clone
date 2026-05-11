package com.payementclone.receipt

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

object ReceiptShare {

    fun shareReceipt(

        context: Context,

        file: File

    ) {

        val uri =

            FileProvider.getUriForFile(

                context,

                "${context.packageName}.provider",

                file
            )

        val intent = Intent().apply {

            action = Intent.ACTION_SEND

            type = "application/pdf"

            putExtra(
                Intent.EXTRA_STREAM,
                uri
            )

            addFlags(
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
        }

        context.startActivity(

            Intent.createChooser(
                intent,
                "Share Receipt"
            )
        )
    }
}