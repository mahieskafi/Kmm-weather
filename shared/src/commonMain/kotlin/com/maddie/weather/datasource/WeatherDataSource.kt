package com.maddie.weather.datasource

import com.maddie.weather.model.WeatherInfo

interface WeatherDataSource {
    suspend fun getWeather(city: String): WeatherInfo
}

