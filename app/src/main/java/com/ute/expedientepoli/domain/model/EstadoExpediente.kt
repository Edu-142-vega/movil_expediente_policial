package com.ute.expedientepoli.domain.model

enum class EstadoExpediente(val valor: String) {
    NUEVO("NUEVO"),
    EN_INVESTIGACION("EN_INVESTIGACIÓN"),
    CERRADO("CERRADO"),
    ARCHIVADO("ARCHIVADO"),
    DESCONOCIDO("DESCONOCIDO");

    companion object {

        fun fromValue(value: String?): EstadoExpediente {
            return entries.find { it.valor.equals(value, ignoreCase = true) }
                ?: DESCONOCIDO
        }
    }
}