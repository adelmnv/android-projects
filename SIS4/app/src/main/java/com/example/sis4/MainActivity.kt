package com.example.sis4

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.room.Room
import com.example.sis4.data.api.ApiClient
import com.example.sis4.data.db.MovieDatabase
import com.example.sis4.data.repository.MovieRepository

import com.example.sis4.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var movieRepository:MovieRepository

    private val adapter = MovieListAdapter(listOf())

    private val apiKey = "e7f7ee05bba209e428928f1e05ad6306"



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        val divider = DividerItemDecoration(this, LinearLayoutManager.VERTICAL)
        binding.recyclerView.addItemDecoration(divider)

        val movieDatabase = setupDatabase()
        movieRepository = MovieRepository(ApiClient.getApiService(), movieDatabase.movieDao())

        loadMovies()

    }
    private fun loadMovies(){
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerView.visibility = View.GONE
        binding.errorText.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val movies = withContext(Dispatchers.IO) {
                    movieRepository.getMovies(apiKey)
                }

                binding.progressBar.visibility = View.GONE

                if (movies.isNotEmpty()) {
                    binding.recyclerView.visibility = View.VISIBLE
                    adapter.updateData(movies)
                } else {
                    binding.errorText.visibility = View.VISIBLE
                    binding.errorText.text = "No data available"
                }
            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.errorText.visibility = View.VISIBLE
                binding.errorText.text = "Error: ${e.message}"
            }
        }
    }

    private fun setupDatabase(): MovieDatabase {
        val db = Room.databaseBuilder(
            applicationContext,
            MovieDatabase::class.java,
            "movie_database"
        ).build()

        return db
    }

    //SIS 4
//    private fun loadMovies(){
//        binding.progressBar.visibility = View.VISIBLE
//        binding.recyclerView.visibility = View.GONE
//        binding.errorText.visibility = View.GONE
//
//        lifecycleScope.launch {
//            try {
//                val movies = withContext(Dispatchers.IO) {
//                    ApiClient.getApiService().getPopularMovies(apiKey).results
//                }
//
//                binding.progressBar.visibility = View.GONE
//                binding.recyclerView.visibility = View.VISIBLE
//                adapter.updateData(movies)
//            } catch (e: Exception) {
//                binding.progressBar.visibility = View.GONE
//                binding.errorText.visibility = View.VISIBLE
//                binding.errorText.text = "Error loading movies: ${e.message}"
//            }
//        }
//    }
}