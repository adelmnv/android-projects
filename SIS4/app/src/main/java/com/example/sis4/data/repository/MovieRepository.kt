package com.example.sis4.data.repository

import com.example.sis4.data.api.ApiService
import com.example.sis4.data.db.MovieDao
import com.example.sis4.data.model.Movie

class MovieRepository(
    private val apiService: ApiService,
    private val movieDao: MovieDao
) {
    suspend fun getMovies(apiKey: String): List<Movie>{
        try{
            val movies = apiService.getPopularMovies(apiKey).results
            movieDao.insertAll(movies)
            return movies
        }
        catch (e: Exception){
            return movieDao.getAll()
        }
    }

}