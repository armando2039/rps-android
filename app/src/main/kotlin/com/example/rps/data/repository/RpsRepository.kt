package com.example.rps.data.repository

import com.example.rps.data.model.RpsMove
import com.example.rps.data.model.RpsPlayResponse
import com.example.rps.data.remote.RpsApiService

class RpsRepository(private val api: RpsApiService) {
    suspend fun play(move: RpsMove): RpsPlayResponse = api.play(move)
}
