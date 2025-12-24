package com.example.basicweatherapp.data.model

/**
 * Data class weather item'ма, который является прогнозом погоды для конкретного времени
 */
data class WeatherItem (
  val main: MainData,
  val weather: List<WeatherCondition>,
  val wind: Wind,
  val dt_txt: String // Дата и время в текстовом формате
)