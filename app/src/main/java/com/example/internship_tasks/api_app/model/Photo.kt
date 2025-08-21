package com.example.internship_tasks.api_app.model

data class Photo(
    val alt: String,
    val avg_color: String,
    val height: Int,
    val id: Int,
    val liked: Boolean,
    val photographer: String,
    val photographer_id: Long,
    val photographer_url: String,
    val src: Src,
    val url: String,
    val width: Int
)