package com.maddie.weather.usecase

import com.maddie.weather.model.WeatherInfo
import com.maddie.weather.repository.WeatherRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch

class GetWeatherUseCase(private val repository: WeatherRepository) {
    private val _weatherFlow = MutableStateFlow<WeatherInfo?>(null)
    val weatherFlow: StateFlow<WeatherInfo?> = _weatherFlow.asStateFlow()

    private val scope = CoroutineScope(Dispatchers.Default)

    fun fetchWeather(city: String) {
        scope.launch {
            val result = repository.getWeather(city)
            _weatherFlow.value = result
        }
    }
}
