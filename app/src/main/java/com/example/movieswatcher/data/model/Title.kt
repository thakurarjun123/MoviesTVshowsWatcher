package com.example.movieswatcher.data.model

data class Title(
    val id: Int,
    val title: String,
    val description: String,
    val releaseDate: Int,
    val posterUrl: String? = null,
    val type: TitleType,
    val imdbRating: String?
)

enum class TitleType {
    MOVIE,
    TV_SHOW
}