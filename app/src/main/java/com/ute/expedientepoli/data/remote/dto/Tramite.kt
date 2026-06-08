package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.ute.expedientepoli.domain.model.Expediente
import com.ute.expedientepoli.domain.model.Movimiento
import com.ute.expedientepoli.domain.model.EstadoExpediente

// Representa una referencia básica (ej. el trámite origen)
data class TramiteReferenciaDto(
    val id: Int,
    val nombre: String,
    val prioridad: String,
)

// Representa un movimiento o actuación dentro del expediente
data class MovimientoDto(
    val id: Int,
    val tramite: TramiteReferenciaDto,
    val observaciones: String,
    @SerializedName("fecha_movimiento") val fechaMovimiento: String,
)

data class ExpedienteDto(
    val id: Int,
    val numero: String,
    val estado: String,
    @SerializedName("responsable_usuario") val responsable: String,
    @SerializedName("num_movimientos") val numMovimientos: Int,
    val movimientos: List<MovimientoDto>,
    @SerializedName("created_at") val createdAt: String,
    @SerializedName("updated_at") val updatedAt: String,
)

data class AddMovimientoRequestDto(
    @SerializedName("tramite_id") val tramiteId: Int,
    val observaciones: String,
)

data class UpdateEstadoRequestDto(
    val estado: String,
)

// ── Mappers ───────────────────────────────────────────────────

fun MovimientoDto.toDomain(): Movimiento = Movimiento(
    id = id,
    tramiteId = tramite.id,
    tramiteNombre = tramite.nombre,
    observaciones = observaciones,
    fechaActuacion = fechaMovimiento,
)

fun ExpedienteDto.toDomain() = Expediente(
    id = id,
    numero = numero,
    estado = EstadoExpediente.fromValue(estado),
    responsable = responsable,
    numMovimientos = numMovimientos,
    movimientos = movimientos.map { it.toDomain() },
    createdAt = createdAt,
    updatedAt = updatedAt,
)