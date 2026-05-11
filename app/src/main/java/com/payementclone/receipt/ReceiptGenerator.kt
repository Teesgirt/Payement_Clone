package com.payementclone.receipt

import android.content.Context
import com.itextpdf.kernel.pdf.PdfWriter
import com.itextpdf.kernel.pdf.PdfDocument
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Paragraph
import com.payementclone.domain.model.Receipt
import java.io.File

object ReceiptGenerator {

    fun generateReceipt(

        context: Context,

        receipt: Receipt

    ): File {

        val file = File(

            context.cacheDir,

            "receipt_${receipt.transactionId}.pdf"
        )

        val writer =
            PdfWriter(file)

        val pdfDocument =
            PdfDocument(writer)

        val document =
            Document(pdfDocument)

        document.add(

            Paragraph(
                "Payement Transaction Receipt"
            )
        )

        document.add(
            Paragraph(
                "Transaction ID: ${receipt.transactionId}"
            )
        )

        document.add(
            Paragraph(
                "Sender: ${receipt.sender}"
            )
        )

        document.add(
            Paragraph(
                "Receiver: ${receipt.receiver}"
            )
        )

        document.add(
            Paragraph(
                "Amount: ₹${receipt.amount}"
            )
        )

        document.add(
            Paragraph(
                "Note: ${receipt.note}"
            )
        )

        document.add(
            Paragraph(
                "Date: ${receipt.date}"
            )
        )

        document.add(
            Paragraph(
                "Status: ${receipt.status}"
            )
        )

        document.close()

        return file
    }
}