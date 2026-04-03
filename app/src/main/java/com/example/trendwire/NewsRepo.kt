package com.example.trendwire

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class NewsRepo private constructor() {
   private val retrofit = Retrofit.Builder()
        .baseUrl("https://newsapi.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    private val api = retrofit.create(NewsCallable::class.java)

    suspend fun getNews(): News {
        return api.GetNews()


    }
    companion object {
        @Volatile
        private var instance: NewsRepo? = null

    fun getInstance(): NewsRepo {
            return instance ?: synchronized(this) {
                instance ?: NewsRepo().also { instance = it }
            }
        }
    }
}