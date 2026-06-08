package com.ute.expedientepoli.data.repository

import com.ute.expedientepoli.data.remote.api.TipoExpedienteApi
import com.ute.expedientepoli.data.remote.dto.toDomain
import com.ute.expedientepoli.data.remote.dto.toRequest
import com.ute.expedientepoli.domain.model.TipoExpediente
import com.ute.expedientepoli.domain.model.TipoExpedientePayload
import com.ute.expedientepoli.domain.repository.TipoExpedienteRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TipoExpedienteRepositoryImpl @Inject constructor(
    private val api: TipoExpedienteApi,
) : TipoExpedienteRepository {

    override suspend fun getTiposExpediente(): Result<List<TipoExpediente>> = runCatching {
        val response = api.getTiposExpediente()
        if (response.isSuccessful) {
            response.body()!!.results.map { it.toDomain() }
        } else {
            error("Error ${response.code()}: ${response.errorBody()?.string()}")
        }
    }

    override suspend fun getTipoExpediente(id: Int): Result<TipoExpediente> = runCatching {
        val response = api.getTipoExpediente(id)
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error ${response.code()}")
    }

    override suspend fun createTipoExpediente(payload: TipoExpedientePayload): Result<TipoExpediente> = runCatching {
        val response = api.createTipoExpediente(payload.toRequest())
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error ${response.code()}: ${response.errorBody()?.string()}")
    }

    override suspend fun updateTipoExpediente(id: Int, payload: TipoExpedientePayload): Result<TipoExpediente> =
        runCatching {
            val response = api.updateTipoExpediente(id, payload.toRequest())
            if (response.isSuccessful) response.body()!!.toDomain()
            else error("Error ${response.code()}: ${response.errorBody()?.string()}")
        }

    override suspend fun deleteTipoExpediente(id: Int): Result<Unit> = runCatching {
        val response = api.deleteTipoExpediente(id)
        if (!response.isSuccessful) error("Error ${response.code()}")
    }
}
