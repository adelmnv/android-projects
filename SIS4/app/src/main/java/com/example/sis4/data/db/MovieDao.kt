package com.example.sis4.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.sis4.data.model.Movie

@Dao
interface MovieDao {
    @Query("SELECT * FROM movies")
    suspend fun getAll(): List<Movie>

    @Insert(onConflict =  OnConflictStrategy.REPLACE )
    suspend fun insertAll(movies: List<Movie>)
}