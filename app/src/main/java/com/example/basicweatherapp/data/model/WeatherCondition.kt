package com.example.basicweatherapp.data.model

/**
 * Data class погодных условий - основные данные + описание
 */
data class WeatherCondition (
    val id: Int,
    val main: String,
    val description: String
)