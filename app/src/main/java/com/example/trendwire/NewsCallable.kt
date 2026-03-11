package com.example.trendwire

import retrofit2.Call
import retrofit2.http.GET

interface NewsCallable {
    @GET("/v2/top-headlines?country=us&category=sports&pageSize=30&apiKey=5ad16a0d03a6403fbc14dd36bf8aeb4c")
    fun GetNews(): Call<News>
}