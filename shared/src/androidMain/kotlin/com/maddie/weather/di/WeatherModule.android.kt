package com.maddie.weather.di

import com.maddie.weather.viewmodel.AndroidWeatherViewModel
import org.koin.dsl.module

val androidWeatherModule = module {
    single { AndroidWeatherViewModel(getWeatherUseCase = get()) }
}

// This module should be loaded together with the shared weatherModule in your Koin initialization (e.g., in MainActivity or Application class):
// startKoin { modules(weatherModule, androidWeatherModule) }
// This ensures AndroidWeatherViewModel is provided for Compose UI.
