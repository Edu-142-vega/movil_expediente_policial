package com.ute.expedientepoli.data.repository

import com.ute.expedientepoli.data.remote.api.ExpedienteApi
import com.ute.expedientepoli.data.remote.dto.EstadoRequestDto
import com.ute.expedientepoli.data.remote.dto.ExpedienteRequestDto
import com.ute.expedientepoli.domain.model.Expediente
import com.ute.expedientepoli.domain.model.ExpedienteFilters
import com.ute.expedientepoli.domain.model.ExpedientePayload
import com.ute.expedientepoli.domain.repository.ExpedienteRepository
import com.ute.expedientepoli.data.remote.dto.toDomain
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ExpedienteRepositoryImpl @Inject constructor(
    private val api: ExpedienteApi
) : ExpedienteRepository {

    override suspend fun getExpedientes(filters: ExpedienteFilters): Result<Pair<List<Expediente>, Int>> = runCatching {
        val queryMap = mutableMapOf<String, String>()
        filters.search?.let { queryMap["search"] = it }
        filters.estado?.let { queryMap["estado"] = it }
        queryMap["page"] = filters.page.toString()
        
        val response = api.getExpedientes(queryMap)
        if (response.isSuccessful) {
            val body = response.body()!!
            Pair(body.results.map { it.toDomain() }, body.count)
        } else {
            error("Error al obtener expedientes: ${response.code()}")
        }
    }

    override suspend fun getExpediente(id: Int): Result<Expediente> = runCatching {
        val response = api.getExpediente(id)
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Expediente no encontrado")
    }

    override suspend fun createExpediente(payload: ExpedientePayload): Result<Expediente> = runCatching {
        val request = ExpedienteRequestDto(
            titulo = payload.numeroCaso, // Mapping may vary based on actual API
            descripcion = payload.descripcion,
            tipoId = 1, // Default or selected
            estado = payload.estado
        )
        val response = api.createExpediente(request)
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error al crear expediente")
    }

    override suspend fun updateExpediente(id: Int, payload: ExpedientePayload): Result<Expediente> = runCatching {
        val request = ExpedienteRequestDto(
            titulo = payload.numeroCaso,
            descripcion = payload.descripcion,
            tipoId = 1,
            estado = payload.estado
        )
        val response = api.updateExpediente(id, request)
        if (response.isSuccessful) response.body()!!.toDomain()
        else error("Error al actualizar expediente")
    }

    override suspend fun deleteExpediente(id: Int): Result<Unit> = runCatching {
        val response = api.deleteExpediente(id)
        if (!response.isSuccessful) error("Error al eliminar")
    }

    override suspend fun cambiarEstado(id: Int, nuevoEstado: String, observaciones: String?): Result<String> = runCatching {
        val response = api.cambiarEstado(id, EstadoRequestDto(nuevoEstado, observaciones))
        if (response.isSuccessful) response.body()!!.message
        else error("Error al cambiar estado")
    }

    override suspend fun getStats(): Result<Map<String, Any>> = runCatching {
        val response = api.getStats()
        if (response.isSuccessful) {
             val stats = response.body()!!
             mapOf("total" to stats.total, "activos" to stats.activos, "cerrados" to stats.cerrados)
        } else error("Error en stats")
    }
}
