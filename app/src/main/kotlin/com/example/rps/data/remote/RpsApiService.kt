package com.example.rps.data.remote

import com.example.rps.data.model.RpsMove
import com.example.rps.data.model.RpsPlayResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RpsApiService {
    @GET("api/rps/play")
    suspend fun play(@Query("move") move: RpsMove): RpsPlayResponse
}
