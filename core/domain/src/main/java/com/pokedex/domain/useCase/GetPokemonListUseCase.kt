package com.pokedex.domain.useCase

import com.pokedex.domain.entity.Pokemon
import com.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonListUseCase @Inject constructor (
    private val repository: PokemonRepository
) : RemoteUseCase<GetPokemonListUseCase.Params, List<Pokemon>> {

    override fun execute(params: Params) = repository.fetchPokemons(
        params.limit, params.offset
    )

    data class Params(val limit: Int, val offset: Int)
}