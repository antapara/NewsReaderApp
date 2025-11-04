package com.example.newsreaderapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsreaderapp.model.Article
import com.example.newsreaderapp.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles = _articles.asStateFlow()

    fun loadNews(apiKey: String, isWifi: Boolean) {
        viewModelScope.launch {
            val response = repository.getNews(apiKey)

            if (response.isSuccessful) {
                val maxArticles = if (isWifi) 20 else 5
                _articles.value = response.body()?.articles?.take(maxArticles) ?: emptyList()
            }
        }
    }
}
