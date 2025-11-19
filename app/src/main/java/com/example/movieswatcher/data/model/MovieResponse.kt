package com.example.movieswatcher.data.model

import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("titles")
    val titles: List<TitleItem>?,
    @SerializedName("total_results")
    val totalResults: Int?
)

data class TitleItem(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String?,
    @SerializedName("year")
    val year: Int,
    @SerializedName("imdb_id")
    val imdb_id: String?,
    @SerializedName("type")
    val type: String?,
    @SerializedName("imdb_rating")
    val imdbRating: String?,
    @SerializedName("tmdb_type")
    val tmdbType: String?,
    @SerializedName("tmdb_id")
    val tmdbId: Int?
)

fun fromTitleItem(item: TitleItem): Title {
    return Title(
        id = item.id,
        title = item.title ?: "Unknown",
        description = "",
        releaseDate = item.year,
        type = when (item.type?.lowercase()) {
            "movie" -> TitleType.MOVIE
            "tv_series" -> TitleType.TV_SHOW
            else -> TitleType.MOVIE
        },
        imdbRating = item.type
    )
}