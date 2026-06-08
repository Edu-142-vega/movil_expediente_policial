package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ExpedienteStatsDto(
    @SerializedName("total_expedientes")
    val total: Int,

    @SerializedName("activos")
    val activos: Int,

    @SerializedName("cerrados")
    val cerrados: Int,

    @SerializedName("pendientes")
    val pendientes: Int
)