package com.payementclone.qr

data class ParsedQr(

    val receiverId: String,

    val amount: String
)

object QrParser {

    fun parse(
        qrData: String
    ): ParsedQr {

        val parts =
            qrData.split("|")

        return ParsedQr(

            receiverId =
                parts.getOrNull(0)
                    ?: "",

            amount =
                parts.getOrNull(1)
                    ?: ""
        )
    }
}