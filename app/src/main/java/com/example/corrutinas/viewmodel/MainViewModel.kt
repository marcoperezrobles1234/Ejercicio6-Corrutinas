package com.example.corrutinas.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainViewModel : ViewModel() {//Proceso

    var resultState by mutableStateOf(value = "")
        private set

    var contador by mutableStateOf(value = 0)
        private set


    fun fetchData() {
        viewModelScope.launch {
            for (i in 1..10 ){
                delay(1000)
                contador = i
            }
        }
        viewModelScope.launch {
            resultState=""
            delay(5000)
            resultState = "Resultado de la web"
        }
    }
}