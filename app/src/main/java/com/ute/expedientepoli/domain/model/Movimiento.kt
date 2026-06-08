package com.ute.expedientepoli.domain.model

data class Movimiento(
    val id: Int,
    val tramiteId: Int,
    val tramiteNombre: String,
    val observaciones: String,
    val fechaActuacion: String,
)
