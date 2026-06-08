package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ExpedienteRequestDto(
    val titulo: String,
    val descripcion: String,
    @SerializedName("tipo_id") val tipoId: Int,
    @SerializedName("estado") val estado: String,
    @SerializedName("agente_id") val agenteId: Int? = null
)