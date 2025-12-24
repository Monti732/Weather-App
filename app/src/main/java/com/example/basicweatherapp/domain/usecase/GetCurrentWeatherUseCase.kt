package com.example.basicweatherapp.domain.usecase

import com.botsheloramela.basicweatherapp.data.repository.WeatherRepository
import com.example.basicweatherapp.data.model.CurrentWeather
import javax.inject.Inject

/**
 * @param weatherRepository репозиторий данных по погоде
 */
class GetCurrentWeatherUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(latitude: Double, longitude: Double): CurrentWeather {
        return weatherRepository.getCurrentWeather(latitude, longitude)
    }
}