package com.example.corrutinas.ui.main

import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.corrutinas.ui.theme.CorrutinasTheme
import com.example.corrutinas.viewmodel.MainViewModel

@Composable
fun CorrutinesApp(mainViewModel: MainViewModel, modifier: Modifier = Modifier) {
    var changecolor by remember {
        mutableStateOf(false)
    }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            changecolor = !changecolor
        },
            colors = ButtonDefaults.buttonColors(
                if (changecolor){ Color.Blue }else{ Color.Red }
            )
        ) {
            Text(text = "Cambio de color")
        }

        Spacer(modifier = modifier.height(30.dp))
        Text(text = "Contador 1: ${mainViewModel.contador1} [s]")
        Spacer(modifier = modifier.height(30.dp))
        Text(text = "Contador 2: ${mainViewModel.contador2} [s]")
        Spacer(modifier = modifier.height(30.dp))

        Text(text = mainViewModel.resultState)
        Spacer(modifier = modifier.height(30.dp))
        Button(onClick = {
            mainViewModel.fetchData()
        }) {
            Text(text = "Realizar Consulta")
        }

    //BOTÓN DE DETENCIÓN
        Button(onClick = {
            mainViewModel.Deter_Procesos()
        },
            colors = ButtonDefaults.buttonColors(Color.Yellow)
        ) {
            Text(text = "Detener Procesos")
        }
    }
}/*
@Preview(showBackground = true)
@Composable
fun CoroutinesAppPreview() {
    CorrutinasTheme {
        CorrutinesApp()
    }
}

*/