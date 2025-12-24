package com.example.basicweatherapp.domain.usecase

import android.location.Location
import com.botsheloramela.basicweatherapp.data.repository.LocationRepository
import javax.inject.Inject

class GetDeviceLocationUseCase @Inject constructor(
    private val locationRepository: LocationRepository
) {
    suspend operator fun invoke(): Location? {
        print("GetDeviceLocationUseCase")
        return locationRepository.getDeviceLocation()
    }
}