package com.example.internship_tasks.news_app.view_model

import com.example.internship_tasks.news_app.model.GetNewsApi
import com.example.internship_tasks.news_app.model.NewsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
@HiltViewModel
class NewsViewModel @Inject constructor(private val newsRepo: NewsRepo) {
    suspend fun newsList(){
        newsRepo.newsList()
    }
}