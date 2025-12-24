package com.example.basicweatherapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Класс [Application] 
 * Нужен что бы можно было использовать Hilt
 */
@HiltAndroidApp
class BasicWeatherAppApplication: Application()