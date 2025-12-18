package com.example.myapplication.data.repository

import com.example.myapplication.data.datasource.GeolocationDatasource
import com.example.myapplication.data.datasource.WeatherDatasource
import com.example.myapplication.model.GeolocationResultList
import com.example.myapplication.model.Weather

class WeatherRepository(val datasource: WeatherDatasource) {


    suspend fun getWeather(lat: Double, lng: Double): Weather = datasource.getWeather(lat, lng)
}
