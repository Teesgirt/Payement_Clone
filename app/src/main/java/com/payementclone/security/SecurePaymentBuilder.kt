package com.payementclone.security

import com.payementclone.data.remote.request.PaymentRequest

object SecurePaymentBuilder {

    fun buildSecureRequest(

        senderId: String,

        receiverId: String,

        amount: String,

        note: String

    ): PaymentRequest {

        val secretKey =
            SecureKeyManager
                .getOrCreateSecretKey()

        val encryptedAmount =
            EncryptionUtils.encrypt(
                amount,
                secretKey
            )

        val encryptedNote =
            EncryptionUtils.encrypt(
                note,
                secretKey
            )

        return PaymentRequest(

            senderId = senderId,

            receiverId = receiverId,

            encryptedAmount =
                encryptedAmount,

            encryptedNote =
                encryptedNote
        )
    }
}