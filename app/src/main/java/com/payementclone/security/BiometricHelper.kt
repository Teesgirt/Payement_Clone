package com.payementclone.security

import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.fragment.app.FragmentActivity
import java.util.concurrent.Executor
import androidx.core.content.ContextCompat

class BiometricHelper(
    private val activity: FragmentActivity
) {

    fun isBiometricAvailable(): Boolean {

        val biometricManager =
            BiometricManager.from(activity)

        return biometricManager.canAuthenticate(
            BiometricManager.Authenticators.BIOMETRIC_STRONG
        ) ==
                BiometricManager.BIOMETRIC_SUCCESS
    }

    fun showBiometricPrompt(

        title: String,

        subtitle: String,

        onSuccess: () -> Unit,

        onError: (String) -> Unit
    ) {

        val executor: Executor =
            ContextCompat.getMainExecutor(activity)

        val biometricPrompt =
            BiometricPrompt(

                activity,

                executor,

                object :
                    BiometricPrompt.AuthenticationCallback() {

                    override fun onAuthenticationSucceeded(
                        result:
                        BiometricPrompt.AuthenticationResult
                    ) {

                        super.onAuthenticationSucceeded(result)

                        onSuccess()
                    }

                    override fun onAuthenticationError(
                        errorCode: Int,
                        errString: CharSequence
                    ) {

                        super.onAuthenticationError(
                            errorCode,
                            errString
                        )

                        onError(errString.toString())
                    }

                    override fun onAuthenticationFailed() {

                        super.onAuthenticationFailed()

                        onError(
                            "Authentication Failed"
                        )
                    }
                }
            )

        val promptInfo =

            BiometricPrompt.PromptInfo.Builder()

                .setTitle(title)

                .setSubtitle(subtitle)

                .setNegativeButtonText("Cancel")

                .build()

        biometricPrompt.authenticate(promptInfo)
    }
}