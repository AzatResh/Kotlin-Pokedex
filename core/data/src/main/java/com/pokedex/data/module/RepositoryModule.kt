package com.pokedex.data.module

import com.pokedex.data.repository.PokemonRepositoryImpl
import com.pokedex.domain.repository.PokemonRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPokemonRepository(
        implementation: PokemonRepositoryImpl,
    ): PokemonRepository
}