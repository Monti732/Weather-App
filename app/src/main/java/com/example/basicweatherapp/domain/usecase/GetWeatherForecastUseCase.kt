package com.example.basicweatherapp.domain.usecase

import com.botsheloramela.basicweatherapp.data.repository.WeatherRepository
import com.example.basicweatherapp.data.model.WeatherForecast
import javax.inject.Inject

/**
 * @param weatherRepository репозиторий данных по погоде
 */
class GetWeatherForecastUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(latitude: Double, longitude: Double): WeatherForecast {
        return weatherRepository.getWeatherForecast(latitude, longitude)
    }
}