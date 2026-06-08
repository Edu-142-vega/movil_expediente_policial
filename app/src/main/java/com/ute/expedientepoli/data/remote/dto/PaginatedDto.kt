package com.ute.expedientepoli.data.remote.dto

 class PaginatedDto<T>(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>,
)