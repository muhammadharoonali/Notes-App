package com.example.internship_tasks.api_app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView

import com.example.internship_tasks.api_app.model.Photo

import com.example.internship_tasks.databinding.WallpaperListBinding



class WallpaperAdapter() : PagingDataAdapter<Photo, WallpaperAdapter.WallpaperViewHolder>(PhotoDiffCallback()){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WallpaperViewHolder {
        val binding  = WallpaperListBinding.inflate(
            LayoutInflater.from
            (parent.context),parent,false)
        return WallpaperViewHolder(binding)

    }
    override fun onBindViewHolder(
        holder: WallpaperViewHolder,
        position: Int
    ) {
        val photo = getItem(position)?: return
        holder.binding.imageId.text = photo.id.toString()




    }
    class WallpaperViewHolder
        (val binding: WallpaperListBinding):
        RecyclerView.ViewHolder(binding.root)

}
class PhotoDiffCallback : DiffUtil.ItemCallback<Photo>() {
    override fun areItemsTheSame(oldItem: Photo, newItem: Photo): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Photo, newItem: Photo): Boolean {
        return oldItem == newItem
    }
}
