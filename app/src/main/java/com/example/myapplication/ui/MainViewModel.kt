package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.DI
import com.example.myapplication.domain.UseCaseResult
import com.example.myapplication.model.GeolocationResultList
import com.example.myapplication.model.Weather
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel(){

    private val _state = MutableStateFlow(MainState())
    val state = _state.asStateFlow()
    val geolocationUseCase = DI.GeolocationUseCase()
    val weatherUseCase = DI.weatherUseCase()
    val currentSearch = MutableStateFlow<String?>("")

    fun search(string: String?) {
        viewModelScope.launch {
            currentSearch.tryEmit(string)

            currentSearch
                .debounce(500L)
                .flatMapLatest {
                    cascadeCall(it)
                }
        }
    }

    suspend fun cascadeCall(name: String?): Flow<String> {
        _state.update {
            it.copy(isLoading = true)
        }

        return flow {
            when (val result = geolocationUseCase.getLatLngByCity(name.orEmpty())) {
                is UseCaseResult.Success<GeolocationResultList> -> {
                    val first = result.data.results?.firstOrNull()
                    _state.update {
                        it.copy(cityName = first?.name)
                    }
                    callWeather(first.latitude, first.Longitude)
                }
                is UseCaseResult.Error<*> -> _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = result.message
                    )
                }
            }

            emit(name.orEmpty())
        }
    }

    suspend fun callWeather(lat: Double?,  lng: Double?) {
        if (lat == null || lng == null) {
            _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = "invalid lat/lng"
                )
            }

            return
        }
        when (val result = weatherUseCase.getWeather(lat, lng)) {
            is UseCaseResult.Success<Weather> -> _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = null,
                    temperature = result.data.currentWeather.temperature?.toString()
                )
            }
            is UseCaseResult.Error<*> -> _state.update {
                it.copy(
                    isLoading = false,
                    errorMessage = result.message
                )
            }
        }
    }
}