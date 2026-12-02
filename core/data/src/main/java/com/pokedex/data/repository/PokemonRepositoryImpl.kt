package com.pokedex.data.repository

import com.pokedex.data.api.PokemonApiService
import com.pokedex.data.mapper.toDomain
import com.pokedex.data.network.NetworkErrorParser
import com.pokedex.domain.entity.Pokemon
import com.pokedex.domain.entity.PokemonDetail
import com.pokedex.domain.outcome.Resource
import com.pokedex.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokemonApiService,
    private val errorParser: NetworkErrorParser
): PokemonRepository {
    override fun fetchPokemons(
        limit: Int,
        offset: Int
    ): Flow<Resource<List<Pokemon>>> {

        return flow<Resource<List<Pokemon>>> {
            emit(Resource.Loading)

            val response = api.fetchPokemons(
                limit = limit,
                offset = offset
            )

            val pokemons = response.results.map { dto -> dto.toDomain() }

            emit(Resource.Success(pokemons))
        }.catch { error ->
            emit(Resource.Error(
                error = errorParser.mapThrowable(error)
            ))
        }

    }

    override fun fetchPokemonDetail(id: Int): Flow<Resource<PokemonDetail>> {
        TODO("Not yet implemented")
    }

}