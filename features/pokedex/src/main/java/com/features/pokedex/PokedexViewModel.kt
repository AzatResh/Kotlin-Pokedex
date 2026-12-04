package com.features.pokedex

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pokedex.domain.entity.Pokemon
import com.pokedex.domain.outcome.DataError
import com.pokedex.domain.outcome.Resource
import com.pokedex.domain.repository.PokemonRepository
import com.pokedex.domain.useCase.GetPokemonListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokedexViewModel @Inject constructor(
//    private val repository: PokemonRepository,
    private val getpokemonListUseCase: GetPokemonListUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PokedexUiState>(PokedexUiState.Loading)
    val uiState: StateFlow<PokedexUiState> get() = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadPokemons()
    }

    fun loadPokemons(){
        if(loadJob?.isActive == true) return

//            loadJob = repository.fetchPokemons(
//                limit = 20,
//                offset = 0,
//            )

        loadJob = viewModelScope.launch {

            getpokemonListUseCase.execute(
                GetPokemonListUseCase.Params(
                    limit = 20,
                    offset = 0,
                )
            ).collect { resource ->
                when(resource) {
                    is Resource.Loading -> _uiState.value = PokedexUiState.Loading
                    is Resource.Error -> _uiState.value = PokedexUiState.Error(resource.error.toString())
                    is Resource.Success -> _uiState.value = PokedexUiState.Success(resource.data)
                }
            }
        }
    }
}

sealed interface PokedexUiState {
    data object Loading : PokedexUiState
    data class Success(val data: List<Pokemon>) : PokedexUiState
    data class Error(val errorMessage: String) : PokedexUiState
}
