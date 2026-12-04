package com.features.pokedex

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.pokedex.domain.entity.Pokemon

@Composable
fun PokedexRoute(
    viewModel: PokedexViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    PokedexScreen(
        state = state,
        onRetry = viewModel::loadPokemons,
        modifier = modifier
    )
}

@Composable
fun PokedexScreen (
    state: PokedexUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        when (state) {
            PokedexUiState.Loading -> CircularProgressIndicator()
            is PokedexUiState.Error -> {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(120.dp)
                ) {
                    Text(
                        state.errorMessage
                    )

                    Button(
                        onClick = onRetry
                    ) {
                        Text("Повторить")
                    }
                }
            }

            is PokedexUiState.Success -> PokemonList(
                pokemonList = state.data
            )
        }
    }
}

@Composable
fun PokemonList(
    pokemonList: List<Pokemon>
) {
   if( pokemonList.isEmpty() ) {
       Text("Пусто")
   } else {
       LazyVerticalGrid (
           columns = GridCells.Fixed(3),
           modifier = Modifier.fillMaxSize(),
           contentPadding = PaddingValues(horizontal =  4.dp, vertical = 16.dp),
           verticalArrangement = Arrangement.spacedBy(4.dp),
           horizontalArrangement = Arrangement.spacedBy(4.dp),
       ) {
         items(
             items = pokemonList,
             key = {pokemon -> pokemon.id}
         ) {
            pokemon -> PokemonCard(pokemon)
         }
       }
   }
}

@Composable
fun PokemonCard (
    pokemon: Pokemon
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .height(120.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(
                Color.Gray.copy(alpha = 0.2F)
            ),
    ) {
        AsyncImage(
            model = pokemon.imageUrl,
            contentDescription = pokemon.name,
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(60.dp).align(Alignment.Center),
        )

        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Text(
                pokemon.id.toString(),
                modifier = Modifier.align(Alignment.End),
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                pokemon.name.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}