package com.example.internship_tasks.api_app.view_model
import androidx.room.Dao
import com.example.internship_tasks.api_app.model.DataWallpaper
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query
@Dao
interface WallpaperList {
    @GET("/v1/curated")

    suspend fun returnWallpaper(@Query("page") page: Int,
                           @Query("limit") limit: Int): Response<DataWallpaper>
}