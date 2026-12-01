package com.pokedex.domain.repository;

import com.pokedex.domain.entity.Pokemon;
import com.pokedex.domain.entity.PokemonDetail
import com.pokedex.domain.outcome.Resource;

import kotlinx.coroutines.flow.Flow

interface PokemonRepository {

    fun fetchPokemons(
        limit: Int,
        offset: Int,
    ): Flow<Resource<List<Pokemon>>>

    fun fetchPokemonDetail(
        id: Int
    ) : Flow<Resource<PokemonDetail>>
}
