package com.maddie.weather.network


import com.maddie.weather.model.WeatherInfo
import com.maddie.weather.model.WeatherResponse
import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import kotlinx.serialization.json.Json

class WeatherApi(private val apiKey: String, private val client: HttpClient) {
    suspend fun getWeather(city: String): WeatherInfo {
        val response: HttpResponse = client.get("https://api.openweathermap.org/data/2.5/weather") {
            parameter("q", city)
            parameter("appid", apiKey)
            parameter("units", "metric")
        }
        val body = response.bodyAsText()
        val dto = Json.decodeFromString<WeatherResponse>(body)
        return WeatherInfo(
            cityName = dto.name,
            temperature = dto.main.temp,
            description = dto.weather.firstOrNull()?.description ?: "",
            icon = dto.weather.firstOrNull()?.icon ?: ""
        )
    }
}
