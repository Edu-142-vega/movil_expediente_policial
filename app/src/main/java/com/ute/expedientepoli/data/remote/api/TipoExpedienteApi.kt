package com.ute.expedientepoli.data.remote.api

import com.ute.expedientepoli.data.remote.dto.*
import retrofit2.Response
import retrofit2.http.*

interface TipoExpedienteApi {
    @GET("categories/") // Ajustado a "categories"
    suspend fun getTiposExpediente(): Response<PaginatedDto<TipoExpedienteDto>>

    @GET("categories/{id}/")
    suspend fun getTipoExpediente(@Path("id") id: Int): Response<TipoExpedienteDto>

    @POST("categories/")
    suspend fun createTipoExpediente(@Body body: TipoExpedienteRequestDto): Response<TipoExpedienteDto>

    @PATCH("categories/{id}/")
    suspend fun updateTipoExpediente(
        @Path("id") id: Int,
        @Body body: TipoExpedienteRequestDto,
    ): Response<TipoExpedienteDto>

    @DELETE("categories/{id}/")
    suspend fun deleteTipoExpediente(@Path("id") id: Int): Response<Unit>

    @GET("categories/stats/")
    suspend fun getStats(): Response<TipoExpedienteStatsDto>
}
