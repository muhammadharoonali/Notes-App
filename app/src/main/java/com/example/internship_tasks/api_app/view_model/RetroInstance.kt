package com.example.internship_tasks.api_app.view_model
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.google.gson.GsonBuilder

class RetroInstance {
    companion object {
        private const val baseUrl = "https://api.pexels.com/"
        private const val apiKey = "eCwSAAxMbqLHeKZilyQ7jrC9vYWUB88BP1PbbqDfAJ4kcTUOOlT9HRTe"

        fun retroBuilder(): Retrofit {
            val headerInterceptor = Interceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("Authorization",apiKey )
                    .build()
                chain.proceed(request)
            }

            val client = OkHttpClient.Builder()
                .addInterceptor(headerInterceptor)
                .build()

            return Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
                .build()
        }
    }

}