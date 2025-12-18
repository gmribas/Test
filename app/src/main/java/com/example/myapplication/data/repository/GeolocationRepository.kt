package com.example.myapplication.data.repository

import com.example.myapplication.data.datasource.GeolocationDatasource
import com.example.myapplication.model.GeolocationResultList

class GeolocationRepository(val datasource: GeolocationDatasource) {


    suspend fun getLatLngByCity(name: String): GeolocationResultList = datasource.getLatLngByCity(name)
}
