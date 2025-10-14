package com.example.sis2

import android.provider.SyncStateContract
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class Adapter (
    private val posts: List<Post>
): RecyclerView.Adapter<Adapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.post_view, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int){
        val post = posts[position]
        Glide.with(holder.itemView.context).load(post.imgUrl).into(holder.imgView)
        holder.categoryView.text = post.category
        holder.headerView.text = post.header
        holder.authorView.text = post.author
        if (!post.isSaved){
            Glide.with(holder.itemView.context).load(Constants.EMPTY_HEART_ICON).into(holder.iconView)
        }else{
            Glide.with(holder.itemView.context).load(Constants.FULL_HEART_ICON).into(holder.iconView)
        }

        holder.iconView.setOnClickListener {
            post.isSaved = !post.isSaved
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = posts.size
    inner class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val imgView: ImageView = itemView.findViewById<ImageView>(R.id.imageView)
        val categoryView: TextView = itemView.findViewById<TextView>(R.id.categoryView)
        val headerView: TextView = itemView.findViewById<TextView>(R.id.headerView)
        val authorView: TextView = itemView.findViewById<TextView>(R.id.authorView)
        val iconView: ImageView = itemView.findViewById<ImageView>(R.id.iconView)
    }
}