package com.example.data.dto

import com.google.gson.annotations.SerializedName

data class PokemonDetailsDto(
    val id: Int,
    val name: String,

    @SerializedName("base_experience")
    val baseExperience: Int?,

    val height: Int,
    val weight: Int,
    val types: List<PokemonTypeSlotDto>,
    val sprites: PokemonSpritesDto,
)

data class PokemonTypeSlotDto(
    val type: PokemonTypeDto,
)

data class PokemonTypeDto(
    val name: String,
)

data class PokemonSpritesDto(
    @SerializedName("front_default")
    val frontDefault: String?,
)