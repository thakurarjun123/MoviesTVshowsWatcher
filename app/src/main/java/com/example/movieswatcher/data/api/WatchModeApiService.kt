package com.example.movieswatcher.data.api

import com.example.movieswatcher.data.model.MovieResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WatchmodeApiService {
    @GET("list-titles/")
    suspend fun getMovies(
        @Query("apiKey") apiKey: String,
        @Query("types") types: String = "movie",
        @Query("limit") limit: Int = 50
    ): Response<MovieResponse>

    @GET("list-titles/")
    suspend fun getTVShows(
        @Query("apiKey") apiKey: String,
        @Query("types") types: String = "tv_series",
        @Query("limit") limit: Int = 50
    ): Response<MovieResponse>
}