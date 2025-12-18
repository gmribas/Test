package com.example.myapplication.domain

import com.example.myapplication.data.repository.WeatherRepository
import com.example.myapplication.model.Weather

class WeatherUseCase(val repository: WeatherRepository) {

    suspend fun getWeather(lat: Double, lng: Double): UseCaseResult<Weather> {
        return try {
            UseCaseResult.Success(repository.getWeather(lat, lng))
        } catch (e: Throwable) {
            UseCaseResult.Error("error getting weather")
        }
    }
}
