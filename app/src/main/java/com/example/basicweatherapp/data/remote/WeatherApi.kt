package com.botsheloramela.basicweatherapp.data.remote

import com.example.basicweatherapp.data.model.CurrentWeather
import com.example.basicweatherapp.data.model.WeatherForecast
import com.example.basicweatherapp.utils.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Интерфейс для openweathermap api 
 */
interface WeatherApi {

    @GET("forecast")
    suspend fun getWeatherForecast(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String = API_KEY,
        @Query("units") units: String = "metric"
    ): WeatherForecast

    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("lat") latitude: Double,
        @Query("lon") longitude: Double,
        @Query("appid") apiKey: String = API_KEY,
        @Query("units") units: String = "metric"
    ): CurrentWeather
}