package com.ute.expedientepoli.domain.repository

import com.ute.expedientepoli.data.remote.dto.AuthResponseDto

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<AuthResponseDto>
    suspend fun register(username: String, email: String, password: String): Result<AuthResponseDto>
    suspend fun logout(): Result<Unit>
    suspend fun getAccessToken(): String?
}
