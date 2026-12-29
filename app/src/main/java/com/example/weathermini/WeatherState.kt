package com.example.weathermini

data class WeatherState(
    val city: String = "",
    val temperature: Double? = null,
    val windSpeed: Double? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)