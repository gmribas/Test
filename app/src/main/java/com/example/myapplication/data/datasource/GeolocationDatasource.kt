package com.example.myapplication.data.datasource

import com.example.myapplication.data.api.GeolocationAPI
import com.example.myapplication.model.GeolocationResultList

class GeolocationDatasource(val api: GeolocationAPI) {

    suspend fun getLatLngByCity(name: String): GeolocationResultList = api.getLatLngByCity(name)
}
