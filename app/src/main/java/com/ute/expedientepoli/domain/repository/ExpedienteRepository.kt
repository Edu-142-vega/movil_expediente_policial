package com.ute.expedientepoli.domain.repository

import com.ute.expedientepoli.domain.model.Expediente
import com.ute.expedientepoli.domain.model.ExpedienteFilters
import com.ute.expedientepoli.domain.model.ExpedientePayload

interface ExpedienteRepository {
    suspend fun getExpedientes(filters: ExpedienteFilters): Result<Pair<List<Expediente>, Int>>
    suspend fun getExpediente(id: Int): Result<Expediente>
    suspend fun createExpediente(payload: ExpedientePayload): Result<Expediente>
    suspend fun updateExpediente(id: Int, payload: ExpedientePayload): Result<Expediente>
    suspend fun deleteExpediente(id: Int): Result<Unit>
    suspend fun cambiarEstado(id: Int, nuevoEstado: String, observaciones: String?): Result<String>
    suspend fun getStats(): Result<Map<String, Any>>
}