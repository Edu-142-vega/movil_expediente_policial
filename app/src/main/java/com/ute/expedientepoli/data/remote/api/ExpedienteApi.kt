package com.ute.expedientepoli.data.remote.api

import com.ute.expedientepoli.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface ExpedienteApi {
    @GET("products/") // Ajustado a "products"
    suspend fun getExpedientes(
        @QueryMap filters: Map<String, String>,
    ): Response<PaginatedDto<ExpedienteDto>>

    @GET("products/{id}/")
    suspend fun getExpediente(@Path("id") id: Int): Response<ExpedienteDto>

    @GET("products/activos/") // Ajustado para buscar expedientes en curso
    suspend fun getExpedientesActivos(): Response<PaginatedDto<ExpedienteDto>>

    @POST("products/")
    suspend fun createExpediente(@Body body: ExpedienteRequestDto): Response<ExpedienteDto>

    @PATCH("products/{id}/")
    suspend fun updateExpediente(
        @Path("id") id: Int,
        @Body body: ExpedienteRequestDto,
    ): Response<ExpedienteDto>

    @DELETE("products/{id}/")
    suspend fun deleteExpediente(@Path("id") id: Int): Response<Unit>

    // Ejemplo: función para cambiar de estado (reemplazo de restock)
    @POST("products/{id}/cambiar-estado/")
    suspend fun cambiarEstado(
        @Path("id") id: Int,
        @Body body: EstadoRequestDto,
    ): Response<EstadoResponseDto>

    @GET("products/stats/")
    suspend fun getStats(): Response<ExpedienteStatsDto>
}