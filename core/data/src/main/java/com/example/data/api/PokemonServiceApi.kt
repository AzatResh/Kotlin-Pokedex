package com.example.data.api

import com.pokedex.data.dto.PaginatedResponseDTO;
import com.pokedex.data.dto.PokemonDTO;

import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

interface PokemonApiService {

    @GET("pokemon")
    suspend fun fetchPokemons(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int,
    ): PaginatedResponseDTO<PokemonDTO>

    @GET("pokemon/{id}")
    suspend fun fetchPokemonDetails(
        @Path("id") id: Int,
    ): PokemonDTO
}
