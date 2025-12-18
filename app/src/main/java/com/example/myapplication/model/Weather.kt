package com.example.myapplication.model

import com.google.gson.annotations.SerializedName

data class Weather(
    val latitude: Double?,
    val Longitude: Double?,
    @SerializedName("generationtime_ms")
    val generationtimeMs: Double?,
    @SerializedName("utc_offset_seconds")
    val utcOffsetSeconds: Long?,
    val timezone: String?,
    @SerializedName("timezone_abbreviation")
    val timezoneAbbreviation: String?,
    val elevation: Long?,
    @SerializedName("current_weather_units")
    val currentWeatherUnits: CurrentWeatherUnits,
    @SerializedName("current_weather")
    val currentWeather: CurrentWeather,
)

data class CurrentWeatherUnits(
    val time: String?,
    val interval: String?,
    val temperature: String?,
    val windspeed: String?,
    val winddirection: String?,
    @SerializedName("is_day")
    val isDay: String?,
    val weathercode: String?,
)

data class CurrentWeather(
    val time: String?,
    val interval: Long?,
    val temperature: Double?,
    val windspeed: Double?,
    val winddirection: Long?,
    @SerializedName("is_day")
    val isDay: Long?,
    val weathercode: Long?,
)
