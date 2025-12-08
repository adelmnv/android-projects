package com.example.sis4

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sis4.data.model.Movie

class MovieListAdapter(
    var movies: List<Movie>
): RecyclerView.Adapter<MovieListAdapter.MyViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movie, parent, false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val movie = movies[position]
        holder.textTitle.text = movie.title
        holder.textDate.text = "Release: ${movie.releaseDate}"
        holder.textOverview.text = movie.overview
        holder.textRating.text = String.format("%.1f", movie.voteAverage)

        val imageUrl = "https://image.tmdb.org/t/p/w500${movie.posterPath}"
        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .into(holder.imagePoster)
    }

    fun updateData(newMovies: List<Movie>) {
        movies = newMovies
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return movies.size
    }

    class MyViewHolder(view: View) : RecyclerView.ViewHolder(view){
        val imagePoster: ImageView = view.findViewById(R.id.imagePoster)
        val textTitle: TextView = view.findViewById(R.id.textTitle)
        val textDate: TextView = view.findViewById(R.id.textDate)
        val textOverview: TextView = view.findViewById(R.id.textOverview)
        val textRating: TextView = view.findViewById(R.id.textRating)

    }
}