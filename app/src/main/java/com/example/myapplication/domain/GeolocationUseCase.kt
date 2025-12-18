package com.example.myapplication.domain

import com.example.myapplication.model.GeolocationResultList
import com.example.myapplication.data.repository.GeolocationRepository

class GeolocationUseCase(val repository: GeolocationRepository) {

    suspend fun getLatLngByCity(name: String): UseCaseResult<GeolocationResultList> {
        return try {
            UseCaseResult.Success(repository.getLatLngByCity(name))
        } catch (e: Throwable) {
            UseCaseResult.Error("error getting geolocation")
        }
    }
}
