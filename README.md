# WeatherMini

Mini weather app: enter a city → get current temperature and wind speed.

## Stack
- Kotlin, Jetpack Compose
- ViewModel + StateFlow
- Kotlin Coroutines (`viewModelScope`, `try/catch`)
- **Retrofit + OkHttp + kotlinx.serialization** (Open-Meteo API)
- Material 3 (`TextField`, `Button`, `Card`, `CircularProgressIndicator`)

## How it works
1. Enter a city name.
2. Tap "Погода" (Weather).
3. App calls Open-Meteo geocoding API → gets coordinates.
4. Calls Open-Meteo forecast API → gets current temperature and wind speed.
5. Shows the result in a card; errors are displayed with a "Retry" button.

## Screenshot
![WeatherMini](screenshot.png)

## How to run
1. Clone the repository
2. Open in Android Studio
3. Run on an emulator (API 24+)
4. Make sure the device has internet access
