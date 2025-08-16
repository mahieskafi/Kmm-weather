package com.maddie.weather.viewmodel

import androidx.lifecycle.ViewModel
import com.maddie.weather.usecase.GetWeatherUseCase
import com.maddie.weather.model.WeatherInfo
import kotlinx.coroutines.flow.StateFlow

class AndroidWeatherViewModel(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {
    val weather: StateFlow<WeatherInfo?> = getWeatherUseCase.weatherFlow

    fun fetchWeather(city: String) {
        getWeatherUseCase.fetchWeather(city)
    }

    override fun onCleared() {
        super.onCleared()
        // If you need to clean up resources, cancel jobs, etc., do it here.
    }
}
