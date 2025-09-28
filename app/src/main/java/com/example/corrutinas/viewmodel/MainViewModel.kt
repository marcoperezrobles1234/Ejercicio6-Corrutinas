package com.example.corrutinas.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class MainViewModel : ViewModel() {//Proceso

    var resultState by mutableStateOf(value = "")
        private set

    var contador1 by mutableStateOf(value = 0)
        private set
    var contador2 by mutableStateOf(value = 0)
        private set


    var job_contadores: Job?=null

    var job_resultadoweb: Job?=null
//FUNCIONES SUSPEND: Aquellas que pueden detenerse y reanudarse
   //Contador 1
    suspend fun f_contador1(){

        for (i in 1..10 ){
            delay(1000)
            contador1 = i
        }
    }

    //Contador 2
    suspend fun f_contador2() {

        for (i in 1..10 ){
            delay(1000)
            contador2 = i
        }
    }

    suspend fun resultado_web(){
        resultState=""
        delay(5000)
        resultState = "Resultado de la web"
    }
    fun fetchData() {
        job_contadores = viewModelScope.launch {
            f_contador1()
            f_contador2()
        }
        job_resultadoweb = viewModelScope.launch {
            resultado_web()
        }
    }
    fun Deter_Procesos(){
        job_contadores?.cancel()

    }
}