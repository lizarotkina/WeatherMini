package com.example.weathermini

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathermini.data.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val repository = WeatherRepository()

    private val _state = MutableStateFlow(WeatherState())
    val state: StateFlow<WeatherState> = _state

    fun setCity(city: String) {
        _state.update { it.copy(city = city) }
    }

    fun load() {
        val city = _state.value.city.trim()
        if (city.isEmpty()) {
            _state.update { it.copy(error = "Введите город") }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            try {
                val (temp, wind) = repository.loadWeather(city)
                _state.update {
                    it.copy(temperature = temp, windSpeed = wind, isLoading = false)
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, error = e.message ?: "Ошибка")
                }
            }
        }
    }
}