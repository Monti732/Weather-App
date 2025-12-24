package com.example.basicweatherapp.utils
import androidx.compose.ui.unit.dp
import com.example.basicweatherapp.BuildConfig

/**
 * Объект с константами для приложения
 */
object Constants {
    const val BASE_URL = "https://api.openweathermap.org/data/2.5/"
    const val API_KEY = BuildConfig.API_KEY

    val SCREEN_PADDING = 16.dp
}