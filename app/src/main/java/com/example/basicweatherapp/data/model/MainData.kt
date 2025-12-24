package com.example.basicweatherapp.data.model

/**
 * Data class основных данных о погоде
 */
data class MainData(
    val temp: Double,
    val pressure: Int,
    val humidity: Int,
    val feels_like: Double,
    val temp_min: Double,
    val temp_max: Double
)