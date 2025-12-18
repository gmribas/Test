package com.example.myapplication.domain

sealed class UseCaseResult<T> {
    class Success<T>(val data: T): UseCaseResult<T>()
    class Error<T>(val message: String): UseCaseResult<T>()
}
