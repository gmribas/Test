package com.example.myapplication.model

import com.google.gson.annotations.SerializedName

data class GeolocationResult(
    val id: Long?,
    val name: String?,
    val latitude: Double?,
    val Longitude: Double?,
    val elevation: Long?,
    @SerializedName("feature_code")
    val featureCode: String?,
    @SerializedName("country_code")
    val countryCode: String?,
    @SerializedName("admin1_id")
    val admin1Id: Long?,
    @SerializedName("admin2_id")
    val admin2Id: Long?,
    val timezone: String?,
    val population: Long?,
    @SerializedName("country_id")
    val countryId: Long?,
    val country: String?,
    val admin1: String?,
    val admin2: String?,
    @SerializedName("admin3_id")
    val admin3Id: Long?,
    val admin3: String?,
    val postcodes: List<String?>?,
)
