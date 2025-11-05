package com.example.sis4

import com.google.gson.annotations.SerializedName

data class MovieResponce (
    @SerializedName("results")
    var results: List<Movie>
)