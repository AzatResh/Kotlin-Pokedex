package com.pokedex.domain.entity

data class PokemonDetail (
    val id: Int,
    val name: String,
    val imageUrl: String,
    val types: List<String>,
    val height: Int,
    val weight: Int,
    val baseExperience: Int,
)