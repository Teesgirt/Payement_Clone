package com.payementclone.security

import android.util.Base64
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

object EncryptionUtils {

    private const val AES_MODE =
        "AES/GCM/NoPadding"

    private const val IV_SIZE = 12

    private const val TAG_SIZE = 128

    fun generateKey(): SecretKey {

        val keyGenerator =
            KeyGenerator.getInstance("AES")

        keyGenerator.init(256)

        return keyGenerator.generateKey()
    }

    fun encrypt(

        plainText: String,

        secretKey: SecretKey

    ): String {

        val cipher =
            Cipher.getInstance(AES_MODE)

        val iv =
            ByteArray(IV_SIZE)

        SecureRandom().nextBytes(iv)

        val spec =
            GCMParameterSpec(
                TAG_SIZE,
                iv
            )

        cipher.init(
            Cipher.ENCRYPT_MODE,
            secretKey,
            spec
        )

        val encrypted =
            cipher.doFinal(
                plainText.toByteArray()
            )

        val combined =
            iv + encrypted

        return Base64.encodeToString(
            combined,
            Base64.DEFAULT
        )
    }

    fun decrypt(

        encryptedText: String,

        secretKey: SecretKey

    ): String {

        val decoded =
            Base64.decode(
                encryptedText,
                Base64.DEFAULT
            )

        val iv =
            decoded.copyOfRange(
                0,
                IV_SIZE
            )

        val encrypted =
            decoded.copyOfRange(
                IV_SIZE,
                decoded.size
            )

        val cipher =
            Cipher.getInstance(AES_MODE)

        val spec =
            GCMParameterSpec(
                TAG_SIZE,
                iv
            )

        cipher.init(
            Cipher.DECRYPT_MODE,
            secretKey,
            spec
        )

        val decrypted =
            cipher.doFinal(encrypted)

        return String(decrypted)
    }
}