package com.pokedex.data.dto

data class PaginatedResponseDTO<T> (
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>,
)