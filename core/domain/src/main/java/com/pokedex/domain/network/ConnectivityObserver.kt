package com.pokedex.domain.network


import kotlinx.coroutines.flow.Flow

interface ConnectivityObserver {
    fun isConnected(): Boolean
    fun observe(): Flow<Boolean>
}

