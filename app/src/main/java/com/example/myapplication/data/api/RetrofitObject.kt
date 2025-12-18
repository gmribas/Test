package com.example.myapplication.data.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

object RetrofitObject {

    private var instance: Retrofit? = null

    fun buildGeolocation(): Retrofit {
        val logging = HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC);
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build();

        if (instance == null) {
            instance = Retrofit
                .Builder()
                .baseUrl("https://geocoding-api.open-meteo.com/v1")
                .client(client)
                .build()
        }
        return instance!!
    }

fun buildWeather(): Retrofit {
        val logging = HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BASIC);
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build();

        if (instance == null) {
            instance = Retrofit
                .Builder()
                .baseUrl("https://api.open-meteo.com/v1")
                .client(client)
                .build()
        }
        return instance!!
    }



}