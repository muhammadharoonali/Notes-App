package com.example.internship_tasks.news_app.model

data class NewsData(
    val articles: List<Article>,
    val status: String,
    val totalResults: Int
)