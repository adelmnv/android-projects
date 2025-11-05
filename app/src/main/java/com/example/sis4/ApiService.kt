package com.example.sis4

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("movie/popular")
    suspend fun getPopularMovies(@Query("api_key") apiKey: String,
                                 @Query("language") language: String = "en-US",
                                 @Query("page") page: Int = 1)
    : MovieResponce
}