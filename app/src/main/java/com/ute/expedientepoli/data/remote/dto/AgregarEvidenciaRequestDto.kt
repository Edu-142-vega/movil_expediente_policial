package com.ute.expedientepoli.data.remote.dto

import com.google.gson.annotations.SerializedName

data class AgregarEvidenciaRequestDto(
    @SerializedName("titulo")
    val titulo: String,

    @SerializedName("descripcion")
    val descripcion: String,

    @SerializedName("tipo_evidencia")
    val tipoEvidencia: String, // Ej: "Fotografía", "Documento", "Objeto"

    @SerializedName("archivo_url")
    val archivoUrl: String? = null // URL o path si subes un archivo adjunto
)