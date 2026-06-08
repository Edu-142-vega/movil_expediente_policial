package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class EstadoResponseDto(
    val message: String,
    @SerializedName("estado_actual") val estadoActual: String
)