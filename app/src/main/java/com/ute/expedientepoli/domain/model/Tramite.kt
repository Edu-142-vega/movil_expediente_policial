package com.ute.expedientepoli.domain.model

enum class EstadoTramite(val value: String, val label: String) {
    PENDIENTE("pending", "Pendiente"),
    EN_PROCESO("in_progress", "En Proceso"),
    REVISADO("reviewed", "Revisado"),
    FINALIZADO("finalized", "Finalizado"),
    ARCHIVADO("archived", "Archivado");

    companion object {
        fun fromValue(value: String): EstadoTramite =
            entries.firstOrNull { it.value == value } ?: PENDIENTE
    }
}

data class MovimientoDetalle(
    val id: Int,
    val expedienteId: Int,
    val descripcionMovimiento: String,
    val responsable: String,
    val fecha: String,
)
data class Tramite(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val prioridad: String,
    val esUrgente: Boolean,
    val isActive: Boolean,
    val categoriaId: Int?,
    val categoriaNombre: String?,
    val createdAt: String
)

data class TramitePayload(
    val titulo: String,
    val descripcion: String,
    val prioridad: String,
    val esUrgente: Boolean,
    val categoriaId: Int
)


