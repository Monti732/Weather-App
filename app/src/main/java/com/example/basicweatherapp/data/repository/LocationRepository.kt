package com.botsheloramela.basicweatherapp.data.repository

import android.location.Location

interface LocationRepository  {
    suspend fun getDeviceLocation(): Location?
}