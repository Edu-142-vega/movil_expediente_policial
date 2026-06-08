package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequestDto(
    val username: String,
    val password: String,
)

data class RegisterRequestDto(
    val username:  String,
    val email:     String,
    val password:  String,
    @SerializedName("password2") val password2: String? = null,
)

data class TokenRefreshRequestDto(
    val refresh: String,
)

data class LogoutRequestDto(
    val refresh: String,
)

data class AuthResponseDto(
    val access:   String,
    val refresh:  String,
    @SerializedName("user_id")  val userId:  Int,
    val username: String,
    val email:    String,
    @SerializedName("is_staff") val isStaff: Boolean,
)

data class TokenRefreshResponseDto(
    val access:  String,
    val refresh: String? = null,
)
