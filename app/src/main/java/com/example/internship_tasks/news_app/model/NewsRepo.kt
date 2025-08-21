package com.example.internship_tasks.news_app.model

import javax.inject.Inject

class NewsRepo  @Inject constructor(private val newsApi: GetNewsApi) {
    suspend fun newsList(){
        newsApi.newsList()
    }
}