package com.example.myapplication.ui

data class MainState(
    val currentQuery: String? = null,
    val cityName: String? = null,
    val temperature: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)