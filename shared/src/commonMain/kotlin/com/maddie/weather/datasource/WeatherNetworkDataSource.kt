package com.maddie.weather.datasource

import com.maddie.weather.model.WeatherInfo
import com.maddie.weather.network.WeatherApi

class WeatherNetworkDataSource(private val api: WeatherApi) : WeatherDataSource {
    override suspend fun getWeather(city: String): WeatherInfo {
        return api.getWeather(city)
    }
}

