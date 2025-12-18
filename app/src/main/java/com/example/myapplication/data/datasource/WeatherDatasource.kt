package com.example.myapplication.data.datasource

import com.example.myapplication.data.api.WeatherAPI
import com.example.myapplication.model.GeolocationResultList
import com.example.myapplication.model.Weather

class WeatherDatasource(val api: WeatherAPI) {

    suspend fun getWeather(lat: Double, lng: Double): Weather = api.getWeather(lat, lng)
}
