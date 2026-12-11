package com.example.bmi_viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import java.util.Locale

class MyViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
    var weightInput by mutableStateOf("")

    private val height: Float
        get() = heightInput.replace(',', '.').toFloatOrNull() ?: 0.0f

    private val weight: Float
        get() = weightInput.replace(',', '.').toFloatOrNull() ?: 0.0f

    val bmi: String
        get() {
            return if (height > 0 && weight > 0) {
                val result = weight / (height * height)
                String.format(Locale.US, "%.1f", result)
            } else {
                "0.0"
            }
        }

    fun changeHeightInput(value: String) {
        heightInput = value
    }

    fun changeWeightInput(value: String) {
        weightInput = value
    }
}