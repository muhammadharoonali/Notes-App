package com.example.internship_tasks.news_app.model

import com.example.internship_tasks.api_app.view_model.RetroInstance
import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object RetroBuilder {
        private const val baseUrl = "https://newsapi.org"
        private const val apiKey = "35cdcbe92c1b4dcdbe066d8db6e214b8"
        @Singleton
        @Provides
    fun retroBuilder(): Retrofit {
            val headerInterceptor = Interceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization", apiKey)
                    .build()
                chain.proceed(request)
            }

            val client = OkHttpClient.Builder()
                .addInterceptor(headerInterceptor)
                .build()

            return Retrofit.Builder()
                .baseUrl(RetroInstance.retroBuilder().baseUrl())
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
                .build()

    }}
