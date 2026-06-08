package com.ute.expedientepoli.domain.model

data class TipoExpediente(
    val id: Int,
    val nombre: String,
    val slug: String,
    val descripcion: String,
    val estaActivo: Boolean,
    val totalCasos: Int,
    val fechaCreacion: String,
)

data class TipoExpedientePayload(
    val nombre: String,
    val slug: String,
    val descripcion: String,
    val estaActivo: Boolean,
)

