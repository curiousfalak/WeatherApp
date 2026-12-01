package com.example.weatherapp.data.remote



import com.example.weatherapp.domain.model.Weather
import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String,
    val main: MainDto,
    val weather: List<ConditionDto>,
    val wind: WindDto
)

data class MainDto(
    val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    val humidity: Int
)

data class ConditionDto(val main: String, val description: String)

data class WindDto(val speed: Double)

// Converts API data -> app data
fun WeatherResponse.toDomain() = Weather(
    city = name,
    temperature = main.temp,
    feelsLike = main.feelsLike,
    humidity = main.humidity,
    condition = weather.firstOrNull()?.main ?: "Unknown",
    description = weather.firstOrNull()?.description ?: "",
    windSpeed = wind.speed
)