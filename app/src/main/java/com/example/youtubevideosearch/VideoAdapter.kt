package com.example.youtubevideosearch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class VideoAdapter(
    private val videos: List<YoutubeItem>
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgThumbnail: ImageView = itemView.findViewById(R.id.imgThumbnail)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvChannel: TextView = itemView.findViewById(R.id.tvChannel)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_video, parent, false)

        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        val video = videos[position]

        holder.tvTitle.text = video.snippet.title
        holder.tvChannel.text = "Channel: ${video.snippet.channelTitle}"
        holder.tvDate.text = "Published: ${video.snippet.publishedAt}"
        holder.tvDescription.text = video.snippet.description

        Glide.with(holder.itemView.context)
            .load(video.snippet.thumbnails.medium.url)
            .into(holder.imgThumbnail)
    }

    override fun getItemCount(): Int {
        return videos.size
    }
}

