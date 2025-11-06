package com.example.firstappfront.models

data class WeatherResponse(
    val current: CurrentWeather
)

data class CurrentWeather(
    val temperature_2m: Float,
    val relative_humidity_2m: Float
)