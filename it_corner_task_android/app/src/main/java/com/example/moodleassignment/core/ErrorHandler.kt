package com.example.moodleassignment.core

import retrofit2.HttpException
import java.io.IOException

object ErrorHandler {
    fun getErrorMessage(e: Throwable): String {
        return when (e) {
            is IOException -> "No internet connection. Please check your network."
            is HttpException -> {
                when (e.code()) {
                    401 -> "Unauthorized access. Please login again."
                    403 -> "You don't have permission to access this."
                    404 -> "Resource not found."
                    in 500..599 -> "Server error. Please try again later."
                    else -> "An unexpected error occurred."
                }
            }
            else -> e.message ?: "An unknown error occurred."
        }
    }
}
