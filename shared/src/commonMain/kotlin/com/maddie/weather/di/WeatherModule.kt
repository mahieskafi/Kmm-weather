package com.maddie.weather.di


import com.maddie.weather.network.WeatherApi
import com.maddie.weather.datasource.WeatherDataSource
import com.maddie.weather.datasource.WeatherNetworkDataSource
import com.maddie.weather.repository.WeatherRepository
import com.maddie.weather.repository.WeatherRepositoryImpl
import com.maddie.weather.usecase.GetWeatherUseCase
import io.ktor.client.*
import org.koin.dsl.module

val weatherModule = module {
    single { HttpClient() }
    single { WeatherApi(apiKey = "9476640235caa219987eb5ff2215aed6", client = get()) }
    single<WeatherDataSource> { WeatherNetworkDataSource(api = get()) }
    single<WeatherRepository> { WeatherRepositoryImpl(dataSource = get()) }
    single { GetWeatherUseCase(repository = get()) }
}
