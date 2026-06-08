package com.ute.expedientepoli.data.repository

import com.ute.expedientepoli.data.remote.api.UserApi
import com.ute.expedientepoli.data.remote.dto.toDomain
import com.ute.expedientepoli.data.remote.dto.toRequest
import com.ute.expedientepoli.domain.model.User
import com.ute.expedientepoli.domain.model.UserPayload
import com.ute.expedientepoli.domain.repository.UserRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val api: UserApi
) : UserRepository {

    override suspend fun getUsers(search: String?, page: Int?): Result<List<User>> = runCatching {
        val response = api.getUsuarios(search = search, page = page)
        if (response.isSuccessful) {
            response.body()!!.results.map { it.toDomain() }
        } else {
            error("Error al obtener usuarios: ${response.code()}")
        }
    }

    override suspend fun getUser(id: Int): Result<User> = runCatching {
        val response = api.getUsuario(id)
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Usuario no encontrado")
    }

    override suspend fun createUser(payload: UserPayload): Result<User> = runCatching {
        val response = api.createUsuario(payload.toRequest())
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error al crear usuario")
    }

    override suspend fun updateUser(id: Int, payload: UserPayload): Result<User> = runCatching {
        val response = api.updateUsuario(id, payload.toRequest())
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error al actualizar usuario")
    }

    override suspend fun deleteUser(id: Int): Result<Unit> = runCatching {
        val response = api.deleteUsuario(id)
        if (!response.isSuccessful) error("Error al eliminar")
    }

    override suspend fun getProfile(): Result<User> = runCatching {
        val response = api.getPerfil()
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("No se pudo obtener el perfil")
    }
}
