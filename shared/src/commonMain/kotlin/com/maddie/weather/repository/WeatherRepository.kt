package com.maddie.weather.repository

import com.maddie.weather.model.WeatherInfo
import com.maddie.weather.datasource.WeatherDataSource


interface WeatherRepository {
    suspend fun getWeather(city: String): WeatherInfo
}



