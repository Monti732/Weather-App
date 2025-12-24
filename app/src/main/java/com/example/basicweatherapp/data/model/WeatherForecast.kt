package com.example.basicweatherapp.data.model

/**
 * Data class прогноза погоды
 */
data class WeatherForecast (
    val list: List<WeatherItem>,
    val city: CityData
)