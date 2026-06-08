package com.ute.expedientepoli.data.repository

import com.ute.expedientepoli.data.local.TokenDataStore
import com.ute.expedientepoli.data.remote.api.AuthApi
import com.ute.expedientepoli.data.remote.dto.AuthResponseDto
import com.ute.expedientepoli.data.remote.dto.LoginRequestDto
import com.ute.expedientepoli.data.remote.dto.LogoutRequestDto
import com.ute.expedientepoli.data.remote.dto.RegisterRequestDto
import com.ute.expedientepoli.domain.repository.AuthRepository
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi,
    private val tokenDataStore: TokenDataStore,
) : AuthRepository {

    override suspend fun register(username: String, email: String, password: String): Result<AuthResponseDto> = runCatching {
        val response = api.register(RegisterRequestDto(username, email, password, password))
        if (response.isSuccessful) {
            val body = response.body()!!
            tokenDataStore.saveTokens(body.access, body.refresh)
            body
        } else {
            val errorBody = response.errorBody()?.string()
            error("Registro fallido: ${errorBody ?: response.code()}")
        }
    }

    override suspend fun login(username: String, password: String): Result<AuthResponseDto> = runCatching {
        val response = api.login(LoginRequestDto(username, password))
        if (response.isSuccessful) {
            val body = response.body()!!
            tokenDataStore.saveTokens(body.access, body.refresh)
            body
        } else {
            val errorBody = response.errorBody()?.string()
            error("Login fallido: ${errorBody ?: response.code()}")
        }
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        val refresh = tokenDataStore.refreshToken.firstOrNull()
        if (refresh != null) {
            api.logout(LogoutRequestDto(refresh))
        }
        tokenDataStore.clearTokens()
    }

    override suspend fun getAccessToken(): String? {
        return tokenDataStore.accessToken.firstOrNull()
    }
}
