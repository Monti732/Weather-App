package com.botsheloramela.basicweatherapp.data.repository

import com.example.basicweatherapp.data.model.CurrentWeather
import com.example.basicweatherapp.data.model.WeatherForecast

/**
 * Паттерн repository для данных погоды
 */
interface WeatherRepository {
    /**
     * Получает прогноз для данных широты и долготы
     */
    suspend fun getWeatherForecast(latitude: Double, longitude: Double): WeatherForecast

    /**
     * Получает погоду для данных широты и долготы
     */
    suspend fun getCurrentWeather(latitude: Double, longitude: Double): CurrentWeather
}