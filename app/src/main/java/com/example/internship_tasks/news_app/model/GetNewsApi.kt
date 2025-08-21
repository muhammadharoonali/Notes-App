package com.example.internship_tasks.news_app.model
import retrofit2.http.GET
interface GetNewsApi {
    @GET("/v2/everything?q=apple&from=2025-08-20&to=2025-08-20&sortBy=popularity")
    suspend fun newsList(): List<NewsData>
}
