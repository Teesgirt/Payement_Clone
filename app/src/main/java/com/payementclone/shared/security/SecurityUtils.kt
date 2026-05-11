package com.payementclone.shared.security

object SecurityUtils {

    fun maskPhone(
        phone: String
    ): String {

        return phone.replaceRange(
            3,
            8,
            "*****"
        )
    }
}