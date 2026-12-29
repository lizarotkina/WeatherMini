package com.example.weathermini.data

import kotlinx.serialization.Serializable

@Serializable
data class GeoResponse(val results: List<GeoResult> = emptyList())

@Serializable
data class GeoResult(val latitude: Double, val longitude: Double, val name: String)

@Serializable
data class WeatherResponse(val current_weather: CurrentWeather? = null)

@Serializable
data class CurrentWeather(val temperature: Double, val windspeed: Double)