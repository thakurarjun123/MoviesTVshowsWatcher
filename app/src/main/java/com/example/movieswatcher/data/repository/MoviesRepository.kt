package com.example.movieswatcher.data.repository

import com.example.movieswatcher.data.api.ApiClient
import com.example.movieswatcher.data.model.Title
import com.example.movieswatcher.data.model.TitleType
import com.example.movieswatcher.data.model.fromTitleItem

class MoviesRepository {
    private val apiService = ApiClient.apiService

    // Replace with your actual Watchmode API key
    private val apiKey = "0KPBaKESUoVBp8LlGuivG8kLcnuLpSKCNdQOEhHs"

    suspend fun getMovies(): Result<List<Title>> {
        return try {
            val response = apiService.getMovies(apiKey = apiKey)
            if (response.isSuccessful && response.body() != null) {
                val titles = response.body()!!.titles?.map { fromTitleItem(it) } ?: emptyList()
                Result.success(titles)
            } else {
                Result.failure(Exception("Failed to fetch movies: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTVShows(): Result<List<Title>> {
        return try {
            val response = apiService.getTVShows(apiKey = apiKey)
            if (response.isSuccessful && response.body() != null) {
                val titles = response.body()!!.titles?.map { fromTitleItem(it) } ?: emptyList()
                Result.success(titles)
            } else {
                Result.failure(Exception("Failed to fetch TV shows: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTitleById(id: Int, type: TitleType): Result<Title> {
        return try {
            val response = when (type) {
                TitleType.MOVIE -> apiService.getMovies(apiKey = apiKey)
                TitleType.TV_SHOW -> apiService.getTVShows(apiKey = apiKey)
            }
            if (response.isSuccessful && response.body() != null) {
                val title = response.body()!!.titles?.firstOrNull { it.id == id }
                if (title != null) {
                    Result.success(fromTitleItem(title))
                } else {
                    Result.failure(Exception("Title not found"))
                }
            } else {
                Result.failure(Exception("Failed to fetch title: ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}