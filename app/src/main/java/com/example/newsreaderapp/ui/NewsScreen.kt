package com.example.newsreaderapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newsreaderapp.model.Article




@Composable
fun NewsScreen(
    viewModel: NewsViewModel,
    modifier: Modifier = Modifier,
    noInternet: Boolean = false
) {
    val articles by viewModel.articles.collectAsState()

    if (noInternet) {
        Text(
            text = "No hay conexión a internet 📵",
            modifier = modifier.padding(16.dp)
        )
        return
    }

    if (articles.isEmpty()) {
        Text(
            text = "Cargando noticias...",
            modifier = modifier.padding(16.dp)
        )
        return
    }

    LazyColumn(modifier = modifier.padding(16.dp)) {
        items(items = articles) { article: Article ->
            Text(
                text = article.title ?: "Sin título",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(8.dp)
            )
            Divider()
        }
    }
}
