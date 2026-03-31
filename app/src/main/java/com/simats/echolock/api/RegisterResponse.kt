package com.simats.echolock.api

data class RegisterResponse(
    val status: String,
    val message: String,
    val user_id: Int? = null
)
