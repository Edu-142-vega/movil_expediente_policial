package com.ute.expedientepoli.domain.repository

import com.ute.expedientepoli.domain.model.TipoExpediente
import com.ute.expedientepoli.domain.model.TipoExpedientePayload

interface TipoExpedienteRepository {
    suspend fun getTiposExpediente(): Result<List<TipoExpediente>>
    suspend fun getTipoExpediente(id: Int): Result<TipoExpediente>
    suspend fun createTipoExpediente(payload: TipoExpedientePayload): Result<TipoExpediente>
    suspend fun updateTipoExpediente(id: Int, payload: TipoExpedientePayload): Result<TipoExpediente>
    suspend fun deleteTipoExpediente(id: Int): Result<Unit>
}
