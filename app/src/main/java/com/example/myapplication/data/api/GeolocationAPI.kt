package com.example.myapplication.data.api

import com.example.myapplication.model.GeolocationResultList
import retrofit2.http.GET
import retrofit2.http.Path

interface GeolocationAPI {

    @GET("/search")
    suspend fun getLatLngByCity(@Path("name") name: String): GeolocationResultList
}
