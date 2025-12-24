package com.example.basicweatherapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    /**
     * Этот companion object позволяет создать Screen object на основе route строки
     * Используется для перехода к экрану на основе route строки
     * Route строка используется для определения экрана, на который нужно перейти
     * (жесть ваще капец)
     */
    companion object {
        fun fromRoute(route: String): Screen? {
            return Screen::class.sealedSubclasses.firstOrNull {
                route.contains(it.qualifiedName.toString())
            }?.objectInstance
        }
    }

    @Serializable
    data object Home : Screen()

    @Serializable
    data object Forecast : Screen()
}