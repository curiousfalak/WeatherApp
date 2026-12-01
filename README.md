# 🌤️ Weather App

A minimal Android app that shows the current weather for any city. Type a city name, tap **Search**, and see the temperature, conditions, humidity, "feels like" temperature and wind speed.

<p align="center">
  <img src="weather.jpeg" width="260" alt="Weather screen" />
</p>

---

## 🧩 Problem

Checking the weather usually means opening a heavy app full of ads and widgets, or searching in a browser and scrolling past clutter. Sometimes you just want a quick answer for one city.

## ✅ Solution

Weather App does one thing well: you enter a city, it fetches live data from a weather API, and shows the result in a clean card. No sign-up and no ads.

---

## ✨ Features

- 🔍 Search the weather for any city
- 🌡️ Current temperature in °C
- ☁️ Weather condition (e.g. Mist, Clear, Rain)
- 💧 Humidity percentage
- 🤔 "Feels like" temperature
- 💨 Wind speed in m/s
- 🎨 Material 3 UI with a clean card layout

### Future improvements

- Weather icons for each condition
- Error message for an invalid city or no internet
- Loading indicator
- 5-day forecast
- Dark theme

---

## 🏗️ Architecture

The app separates the screen, the logic and the network call:

```
UI (search field, button, weather card)
        │  city name / observed state
        ▼
ViewModel (holds screen state)
        │
        ▼
Repository (single access point for weather data)
        │
        ▼
Weather API (REST request, JSON response)
```

**Flow:** the user enters a city and taps **Search** → the app sends a request to the weather API → the JSON response is parsed → the weather card updates with the new data.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Platform | Android |
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM |
| Networking | REST API (JSON) |
| Data source | Weather API (e.g. OpenWeatherMap) |

---

## 🚀 Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/<repo-name>.git
   ```
2. Get a free API key from [OpenWeatherMap](https://openweathermap.org/api) and add it to `local.properties`:
   ```properties
   WEATHER_API_KEY=your_api_key_here
   ```
3. Open the project in Android Studio, wait for Gradle sync, and run it on an emulator or device.

> ⚠️ The API key is not included in this repository. Never commit your own key to GitHub.

To build an APK: `./gradlew assembleDebug`

---

## 📱 How to Use

1. Open the app.
2. Enter a city name in the **Enter city name** field.
3. Tap **Search**.
4. See the temperature, condition, humidity, feels-like temperature and wind speed.

---

## 👤 Author

**Your Name**
GitHub: https://github.com/<your-username>
