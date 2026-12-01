package com.pokedex.domain.outcome

sealed interface DataError {
    data object Network : DataError
    data object NotFound : DataError
    data class Http(val code: Int) : DataError
    data object Unknown : DataError
}