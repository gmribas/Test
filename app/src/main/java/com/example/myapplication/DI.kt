package com.example.myapplication

import com.example.myapplication.data.api.GeolocationAPI
import com.example.myapplication.data.api.RetrofitObject
import com.example.myapplication.data.api.WeatherAPI
import com.example.myapplication.data.datasource.GeolocationDatasource
import com.example.myapplication.data.datasource.WeatherDatasource
import com.example.myapplication.data.repository.GeolocationRepository
import com.example.myapplication.data.repository.WeatherRepository
import com.example.myapplication.domain.GeolocationUseCase
import com.example.myapplication.domain.WeatherUseCase

object DI {

    fun geolocationDatasource(): GeolocationDatasource = GeolocationDatasource(
        RetrofitObject.buildGeolocation().create(GeolocationAPI::class.java)
    )

    fun geolocationRepository(): GeolocationRepository = GeolocationRepository(geolocationDatasource())

    fun GeolocationUseCase(): GeolocationUseCase = GeolocationUseCase(geolocationRepository())


    fun weatherDatasource(): WeatherDatasource = WeatherDatasource(
        RetrofitObject.buildGeolocation().create(WeatherAPI::class.java)
    )

    fun weatherRepository()= WeatherRepository(weatherDatasource())

    fun weatherUseCase() = WeatherUseCase(weatherRepository())
}