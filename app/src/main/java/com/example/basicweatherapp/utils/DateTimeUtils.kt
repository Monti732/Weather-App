package com.example.basicweatherapp.utils

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

/**
 * Utility класс для работы с датой и временем
 */
object DateTimeUtils {
    private val dateFormat = DateTimeFormatter.ofPattern("d MMMM, EEEE")

    /**
     * Получает дату в формате "d MMMM, EEEE".
     */
    fun getCurrentDate(): String {
        val currentDate = LocalDate.now()
        return currentDate.format(dateFormat)
    }

    /**
     * Парсит текст даты и времени в timestamp читаемый системой
     */
    fun parseDtTxtToTimestamp(dtTxt: String): Long {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        val localDateTime = LocalDateTime.parse(dtTxt, formatter)
        return localDateTime.atZone(ZoneId.systemDefault()).toEpochSecond()
    }

    /**
     * Тоже самое только в формат 3 AM и тд
     */
    fun parseDtTxtToHour(dtTxt: String): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        val localDateTime = LocalDateTime.parse(dtTxt, formatter)
        return localDateTime.format(DateTimeFormatter.ofPattern("h a"))
    }

    /**
     * Формат 6 сентября и тд 
     */
    fun parseDtTxtToDayMonth(dtTxt: String): String {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        val localDateTime = LocalDateTime.parse(dtTxt, formatter)
        return localDateTime.format(DateTimeFormatter.ofPattern("d MMMM"))
    }

}