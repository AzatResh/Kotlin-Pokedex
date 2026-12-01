package com.pokedex.domain.useCase

import com.pokedex.domain.entity.PokemonDetail
import com.pokedex.domain.repository.PokemonRepository
import javax.inject.Inject

class GetPokemonDetailUseCase @Inject constructor(
    private val repository: PokemonRepository
) : RemoteUseCase<GetPokemonDetailUseCase.Params, PokemonDetail> {

    override fun execute(params: Params) = repository.fetchPokemonDetail(
        params.id
    )
    
    data class Params(val id: Int)
}