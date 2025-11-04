package com.example.newsreaderapp

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.newsreaderapp.api.RetrofitInstance
import com.example.newsreaderapp.ui.theme.NewsReaderAppTheme
import com.example.newsreaderapp.utils.NetworkUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.ui.unit.dp




class MainActivity : ComponentActivity() {

    // 🔑 Tu API Key
    private val apiKey = "ffc913442c394663b33a80bb5bdba903"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        var newsTitles by mutableStateOf("Cargando noticias...")

        // ✅ Detectar tipo de conexión
        val networkType = NetworkUtils.getNetworkType(this)

        if (networkType == "NONE") {
            newsTitles = "No hay conexión a internet"
        } else {

            val isWifi = networkType == "WIFI"
            val maxArticles = if (isWifi) 20 else 5  // Optimización: más noticias en WiFi

            // ✅ Consumir API si hay conexión
            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    val response = RetrofitInstance.api.getTopHeadlines("us", apiKey).execute()

                    withContext(Dispatchers.Main) {
                        if (response.isSuccessful) {
                            val articles = response.body()?.articles?.take(maxArticles) ?: emptyList()

                            newsTitles = if (articles.isNotEmpty()) {
                                articles.joinToString("\n\n") { it.title ?: "Sin título" }
                            } else {
                                "No se encontraron noticias."
                            }

                        } else {
                            newsTitles = "Error al obtener noticias: ${response.code()}"
                        }
                    }

                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        newsTitles = "Error de conexión: ${e.message}"
                        Log.e("NewsAPI", "Error: ${e.message}")
                    }
                }
            }
        }

        // ✅ Mostrar en Compose
        setContent {
            NewsReaderAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NewsScreen(
                        text = newsTitles,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun NewsScreen(text: String, modifier: Modifier = Modifier) {
    Text(text = text, modifier = modifier.padding(16.dp))
}

@Preview(showBackground = true)
@Composable
fun PreviewNewsScreen() {
    NewsReaderAppTheme {
        NewsScreen("Vista previa de noticias")
    }
}
