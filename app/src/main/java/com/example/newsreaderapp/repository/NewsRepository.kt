package com.example.newsreaderapp.repository

import com.example.newsreaderapp.network.RetrofitClient

class NewsRepository {
    suspend fun getNews(apiKey: String) = RetrofitClient.api.getTopHeadlines(apiKey = apiKey)
}
