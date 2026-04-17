package com.kotfow.utils

object Validators {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")

    fun isValidEmail(value: String): Boolean = emailRegex.matches(value.trim())

    fun isValidPhone(value: String): Boolean {
        val digits = value.filter(Char::isDigit)
        return digits.length in 10..15
    }

    fun isValidOtp(value: String): Boolean = value.length == 6 && value.all(Char::isDigit)
}
