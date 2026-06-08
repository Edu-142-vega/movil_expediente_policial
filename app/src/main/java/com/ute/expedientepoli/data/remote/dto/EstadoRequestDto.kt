package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class EstadoRequestDto(
    @SerializedName("nuevo_estado") val nuevoEstado: String,
    @SerializedName("observaciones") val observaciones: String? = null
)