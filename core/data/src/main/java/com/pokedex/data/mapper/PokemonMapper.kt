package com.pokedex.data.mapper

import com.pokedex.data.dto.PokemonDTO
import com.pokedex.domain.entity.Pokemon

fun PokemonDTO.toDomain() : Pokemon {
    val id = url
        .trimEnd('/')
        .substringAfterLast('/')
        .toInt()

    return Pokemon(
        id = id,
        name = name,
        imageUrl =
            "https://raw.githubusercontent.com/PokeAPI/sprites/" +
                    "master/sprites/pokemon/other/official-artwork/$id.png",
    )
}