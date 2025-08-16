package com.maddie.weatherkmm

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import weatherkmm.composeapp.generated.resources.Res
import weatherkmm.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        WeatherScreen()
    }
}