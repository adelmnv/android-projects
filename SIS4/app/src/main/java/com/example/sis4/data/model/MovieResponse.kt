package com.example.sis4.data.model

import com.google.gson.annotations.SerializedName

data class MovieResponse (
    @SerializedName("results")
    var results: List<Movie>
)