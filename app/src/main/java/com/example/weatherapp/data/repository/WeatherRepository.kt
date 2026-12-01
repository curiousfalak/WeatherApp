package com.example.weatherapp.data.repository

import com.example.weatherapp.data.remote.WeatherApi
import com.example.weatherapp.data.remote.toDomain
import com.example.weatherapp.domain.model.Weather
import retrofit2.HttpException
import java.io.IOException

private const val API_KEY = "dd4130cfdfeaed81f1b13b6e5197d92e"

class WeatherRepository(private val api: WeatherApi) {

    suspend fun getWeather(city: String): Result<Weather> = try {
        Result.success(api.getWeather(city = city, apiKey = API_KEY).toDomain())
    } catch (e: HttpException) {
        Result.failure(Exception(
            when (e.code()) {
                404 -> "City not found. Check the spelling."
                401 -> "Invalid API key."
                429 -> "Too many requests. Try again later."
                else -> "Server error (${e.code()})."
            }
        ))
    } catch (e: IOException) {
        Result.failure(Exception("No internet connection."))
    } catch (e: Exception) {
        Result.failure(Exception("Something went wrong."))
    }
}