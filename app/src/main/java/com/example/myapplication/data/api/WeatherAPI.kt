package com.example.myapplication.data.api

import com.example.myapplication.model.Weather
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherAPI {

    @GET("")
    suspend fun getWeather(@Query("latitude") lat: Double, @Query("longitude") lng: Double): Weather
}
