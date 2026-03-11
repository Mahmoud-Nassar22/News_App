package com.example.trendwire

data class News(
    val articles: ArrayList<Articles>
)


data class Articles(
    val urlToImage: String,
    val title: String,
    val description: String,
    val url: String

)
