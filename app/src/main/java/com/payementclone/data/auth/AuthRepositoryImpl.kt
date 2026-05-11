package com.payementclone.data.repository.impl

import android.app.Activity
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.payementclone.data.auth.AuthState
import com.payementclone.domain.repository.AuthRepository
import java.util.concurrent.TimeUnit

class AuthRepositoryImpl : AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    private var verificationId: String = ""

    override fun sendOtp(
        phone: String,
        activity: Activity,
        onResult: (AuthState) -> Unit
    ) {

        onResult(AuthState.Loading)

        val callbacks =
            object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                override fun onVerificationCompleted(
                    credential: PhoneAuthCredential
                ) {

                    auth.signInWithCredential(credential)
                        .addOnCompleteListener {

                            if (it.isSuccessful) {

                                onResult(
                                    AuthState.Success(
                                        "OTP Verified"
                                    )
                                )
                            }
                        }
                }

                override fun onVerificationFailed(
                    e: FirebaseException
                ) {

                    onResult(
                        AuthState.Error(
                            e.message ?: "Authentication Failed"
                        )
                    )
                }

                override fun onCodeSent(
                    verificationIdParam: String,
                    token: PhoneAuthProvider.ForceResendingToken
                ) {

                    verificationId = verificationIdParam

                    onResult(
                        AuthState.Success(
                            "OTP Sent"
                        )
                    )
                }
            }

        val options =
            PhoneAuthOptions.newBuilder(auth)
                .setPhoneNumber(phone)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(activity)
                .setCallbacks(callbacks)
                .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    override fun verifyOtp(
        otp: String,
        onResult: (AuthState) -> Unit
    ) {

        onResult(AuthState.Loading)

        if (verificationId.isEmpty()) {
            onResult(AuthState.Error("Verification ID is missing. Please resend OTP."))
            return
        }

        val credential =
            PhoneAuthProvider.getCredential(
                verificationId,
                otp
            )

        auth.signInWithCredential(credential)
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    onResult(
                        AuthState.Success(
                            "Login Successful"
                        )
                    )

                } else {

                    onResult(
                        AuthState.Error(
                            it.exception?.message
                                ?: "Invalid OTP"
                        )
                    )
                }
            }
    }
}