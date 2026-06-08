package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.ute.expedientepoli.domain.model.TipoExpediente
import com.ute.expedientepoli.domain.model.TipoExpedientePayload

data class TipoExpedienteDto(
    val id:             Int,
    val nombre:         String,
    val slug:           String,
    val descripcion:    String,
    @SerializedName("esta_activo")      val estaActivo:    Boolean,
    @SerializedName("total_casos")      val totalCasos:     Int,
    @SerializedName("fecha_creacion")   val fechaCreacion: String,
)

data class TipoExpedienteRequestDto(
    val nombre:      String,
    val slug:        String,
    val descripcion: String,
    @SerializedName("esta_activo") val estaActivo: Boolean,
)

data class TipoExpedienteStatsDto(
    val total:    Int,
    val activos:  Int,
    val inactivos: Int,
)

// ── Mappers ───────────────────────────────────────────────────

fun TipoExpedienteDto.toDomain() = TipoExpediente(
    id            = id,
    nombre        = nombre,
    slug          = slug,
    descripcion   = descripcion,
    estaActivo    = estaActivo,
    totalCasos    = totalCasos,
    fechaCreacion = fechaCreacion,
)

fun TipoExpedientePayload.toRequest() = TipoExpedienteRequestDto(
    nombre      = nombre,
    slug        = slug,
    descripcion = descripcion,
    estaActivo  = estaActivo,
)
