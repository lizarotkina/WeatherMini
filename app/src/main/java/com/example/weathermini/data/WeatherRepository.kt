package com.example.weathermini.data

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class WeatherRepository {
    private val json = Json { ignoreUnknownKeys = true }

    private val geoApi: ApiService = Retrofit.Builder()
        .baseUrl("https://geocoding-api.open-meteo.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(ApiService::class.java)

    private val weatherApi: ApiService = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()
        .create(ApiService::class.java)

    suspend fun loadWeather(city: String): Pair<Double, Double> {
        val geo = geoApi.geocode(city)
        val first = geo.results.firstOrNull()
            ?: throw IllegalArgumentException("Город не найден: $city")
        val weather = weatherApi.forecast(first.latitude, first.longitude)
        val current = weather.current_weather
            ?: throw IllegalStateException("Нет данных о погоде")
        return current.temperature to current.windspeed
    }
}