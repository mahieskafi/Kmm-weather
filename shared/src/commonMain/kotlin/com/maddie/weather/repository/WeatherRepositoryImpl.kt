package com.maddie.weather.repository

import com.maddie.weather.datasource.WeatherDataSource
import com.maddie.weather.model.WeatherInfo


open class WeatherRepositoryImpl(private val dataSource: WeatherDataSource) : WeatherRepository {
    override suspend fun getWeather(city: String): WeatherInfo {
        return dataSource.getWeather(city)
    }
}