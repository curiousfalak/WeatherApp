package com.example.weatherapp.ui



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.remote.RetrofitInstance
import com.example.weatherapp.data.repository.WeatherRepository
import com.example.weatherapp.domain.model.Weather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// The 4 possible screen states
sealed interface WeatherUiState {
    data object Idle : WeatherUiState                              // nothing searched yet
    data object Loading : WeatherUiState                           // waiting for API
    data class Success(val weather: Weather) : WeatherUiState      // got data
    data class Error(val message: String) : WeatherUiState         // something failed
}

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository(RetrofitInstance.api)
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun searchCity(city: String) {
        val query = city.trim()
        if (query.isEmpty()) {
            _uiState.value = WeatherUiState.Error("Please enter a city name.")
            return
        }

        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            repository.getWeather(query).fold(
                onSuccess = { _uiState.value = WeatherUiState.Success(it) },
                onFailure = { _uiState.value = WeatherUiState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}