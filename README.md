# 🌤️ Weather App

A minimal Android app that shows the current weather for any city. Type a city name, tap **Search**, and instantly see the temperature, conditions, humidity, "feels like" temperature and wind speed.

<p align="center">
  <img src="weather.jpeg" width="260" alt="Weather screen" />
</p>

---

## 🧩 Problem

Checking the weather usually means opening a heavy app full of ads, widgets, and permission requests, or searching in a browser and scrolling past clutter. Sometimes you just want a quick answer for a specific city.

## ✅ Solution

Weather App does one thing well: you enter a city, and it fetches live data from a weather API and displays it in a clean, readable card. No sign-up, no location permission, no ads.

---

## ✨ Features

- 🔍 **City search**: get weather for any city worldwide
- 🌡️ **Current temperature** in °C, displayed prominently
- ☁️ **Weather condition** (e.g. Mist, Clear, Rain) with description
- 💧 **Humidity** percentage
- 🤔 **Feels-like** temperature
- 💨 **Wind speed** in m/s
- 🎨 **Material 3 UI** with a clean card layout

### Roadmap

- [ ] Weather icons matching conditions
- [ ] Error handling for invalid city / no internet
- [ ] Loading indicator
- [ ] Auto-detect current location (GPS)
- [ ] 5-day forecast
- [ ] °C / °F toggle
- [ ] Save last searched city
- [ ] Dark theme

---

## 🏗️ Architecture

The app follows **MVVM** with a repository layer that talks to a REST API.

```
┌──────────────────────────────────────────┐
│                UI Layer                  │
│  WeatherScreen: search field, button,    │
│  weather card                            │
└───────────▲──────────────────┬───────────┘
            │ observes state   │ search(city)
┌───────────┴──────────────────▼───────────┐
│               ViewModel                  │
│  WeatherViewModel: UI state, loading/    │
│  error handling                          │
└───────────▲──────────────────┬───────────┘
            │                  │
┌───────────┴──────────────────▼───────────┐
│              Repository                  │
│  WeatherRepository                       │
└───────────▲──────────────────┬───────────┘
            │                  │
┌───────────┴──────────────────▼───────────┐
│           Remote Data Source             │
│  Retrofit service → OpenWeatherMap API   │
└──────────────────────────────────────────┘
```

### Data flow

1. User types a city name and taps **Search**.
2. The ViewModel calls the repository, which sends an HTTP request to the weather API.
3. The JSON response is parsed into a data model.
4. The UI state updates and the weather card re-renders with the new data.

### API used

The data shown (main condition, description, humidity, feels-like, wind in m/s) matches the **OpenWeatherMap Current Weather API**:

```
GET https://api.openweathermap.org/data/2.5/weather?q={city}&units=metric&appid={API_KEY}
```

### Suggested project structure

```
app/
└── src/main/java/com/example/weather/
    ├── data/
    │   ├── WeatherResponse.kt
    │   ├── WeatherApi.kt
    │   └── WeatherRepository.kt
    ├── ui/
    │   ├── WeatherScreen.kt
    │   └── theme/
    ├── viewmodel/WeatherViewModel.kt
    └── MainActivity.kt
```

---

## 🛠️ Tech Stack

| Layer        | Technology                               |
|--------------|------------------------------------------|
| Language     | Kotlin                                   |
| UI           | Jetpack Compose + Material 3             |
| Architecture | MVVM, Repository pattern                 |
| Networking   | Retrofit + Gson / Moshi                  |
| Async        | Kotlin Coroutines, StateFlow             |
| API          | OpenWeatherMap Current Weather API       |
| Build        | Gradle (Kotlin DSL), Android Studio      |
| Min SDK      | 24 (Android 7.0)                         |

> **Note:** adjust this section to match your actual stack.

---

## 🚀 Getting Started

### Prerequisites

- Android Studio (latest stable)
- JDK 17
- A free API key from [OpenWeatherMap](https://openweathermap.org/api)

### Setup

```bash
git clone https://github.com/<your-username>/weather-app.git
cd weather-app
```

1. Add your API key to `local.properties` (this file is git-ignored):

   ```properties
   WEATHER_API_KEY=your_api_key_here
   ```

2. Expose it through `BuildConfig` in `app/build.gradle.kts`.
3. Open the project in Android Studio, sync Gradle, and click **Run ▶**.

> ⚠️ Never commit your API key to GitHub.

### Build APK

```bash
./gradlew assembleDebug
```

---

## 📱 Usage

1. Open the app.
2. Enter a city name in the **Enter city name** field.
3. Tap **Search**.
4. View the temperature, condition, humidity, feels-like temperature and wind speed.

---

## 🤝 Contributing

1. Fork the repo
2. Create a branch: `git checkout -b feature/my-feature`
3. Commit your changes: `git commit -m "Add my feature"`
4. Push and open a Pull Request

## 📄 License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
