package com.ute.expedientepoli.domain.model

data class Expediente(
    val id: Int,
    val numero: String,
    val estado: EstadoExpediente,
    val responsable: String,
    val numMovimientos: Int,
    val movimientos: List<Movimiento>,
    val createdAt: String,
    val updatedAt: String,
)

data class ExpedientePayload(
    val numeroCaso: String,
    val descripcion: String,
    val estado: String,
)

data class ExpedienteFilters(
    val search: String? = null,
    val estado: String? = null,
    val page: Int = 1,
    val pageSize: Int = 12,
)
