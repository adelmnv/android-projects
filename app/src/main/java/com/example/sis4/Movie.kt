package com.example.sis4

import com.google.gson.annotations.SerializedName

data class Movie (
    @SerializedName("id")
    var id: Int,
    @SerializedName("title")
    var title: String,
    @SerializedName("release_date")
    var releaseDate: String,
    @SerializedName("vote_average")
    var voteAverage: Float,
    @SerializedName("poster_path")
    var posterPath: String,
    @SerializedName("overview")
    var overview: String
)