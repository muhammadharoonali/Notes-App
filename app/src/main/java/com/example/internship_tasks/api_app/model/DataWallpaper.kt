package com.example.internship_tasks.api_app.model
data class DataWallpaper(
    val page: Int,
    val per_page: Int,
    val photos: List<Photo>,
    val total_results: Int,
    val next_page: String?
)
