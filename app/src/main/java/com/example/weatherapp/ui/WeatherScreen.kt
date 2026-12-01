package com.example.weatherapp.ui



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapp.domain.model.Weather

@Composable
fun WeatherScreen(viewModel: WeatherViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    var city by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp).statusBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Weather", fontSize = 28.sp, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            label = { Text("Enter city name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { viewModel.searchCity(city) })
        )
        Spacer(Modifier.height(12.dp))

        Button(onClick = { viewModel.searchCity(city) }, modifier = Modifier.fillMaxWidth()) {
            Text("Search")
        }
        Spacer(Modifier.height(32.dp))

        // The screen simply reacts to the state
        when (val s = state) {
            WeatherUiState.Idle -> Text("Search a city to see the weather.")
            WeatherUiState.Loading -> CircularProgressIndicator()
            is WeatherUiState.Error -> Text(
                s.message, color = MaterialTheme.colorScheme.error, textAlign = TextAlign.Center
            )
            is WeatherUiState.Success -> WeatherCard(s.weather)
        }
    }
}

@Composable
private fun WeatherCard(w: Weather) {
    Card(modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(4.dp)) {
        Column(
            modifier = Modifier.padding(24.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(w.city, fontSize = 24.sp, style = MaterialTheme.typography.titleLarge)
            Text("${w.temperature.toInt()}°C", fontSize = 64.sp)
            Text(w.condition, fontSize = 20.sp)
            Text(w.description.replaceFirstChar { it.uppercase() })

            Spacer(Modifier.height(20.dp))
            HorizontalDivider()
            Spacer(Modifier.height(16.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Info("Humidity", "${w.humidity}%")
                Info("Feels like", "${w.feelsLike.toInt()}°C")
                Info("Wind", "${w.windSpeed} m/s")
            }
        }
    }
}

@Composable
private fun Info(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}