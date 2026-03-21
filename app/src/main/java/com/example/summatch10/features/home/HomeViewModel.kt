package com.example.summatch10.features.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class HomeViewModel : ViewModel() {
    var userName by mutableStateOf("")
        private set

    fun onNameChange(newName: String) {
        userName = newName
    }

    val isNameValid: Boolean
        get() = userName.isNotBlank() && userName.length >= 3
}
