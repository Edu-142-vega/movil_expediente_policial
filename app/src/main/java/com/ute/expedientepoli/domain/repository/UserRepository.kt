package com.ute.expedientepoli.domain.repository

import com.ute.expedientepoli.domain.model.User
import com.ute.expedientepoli.domain.model.UserPayload

interface UserRepository {
    suspend fun getUsers(search: String? = null, page: Int? = null): Result<List<User>>
    suspend fun getUser(id: Int): Result<User>
    suspend fun createUser(payload: UserPayload): Result<User>
    suspend fun updateUser(id: Int, payload: UserPayload): Result<User>
    suspend fun deleteUser(id: Int): Result<Unit>
    suspend fun getProfile(): Result<User>
}
