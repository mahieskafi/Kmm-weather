package com.maddie.weather.di

import com.maddie.weather.repository.WeatherRepositoryImpl
import org.koin.core.Koin
import org.koin.core.component.KoinComponent
import org.koin.core.module.Module
import org.koin.core.parameter.parametersOf
import kotlin.jvm.JvmStatic


object KoinInitializer : KoinComponent {
    private var started = false

    @JvmStatic
    fun initKoin(vararg modules: Module) {
        if (!started) {
            org.koin.core.context.startKoin {
                modules(modules.toList())
            }
            started = true
        }
    }

    @JvmStatic
    fun getKoinInstance(): Koin = getKoin()
    @JvmStatic
    fun initWeatherKoin() {
        initKoin(weatherModule)
    }

    // Generic resolver for Swift
    @JvmStatic
    fun getWeatherRepository(): WeatherRepositoryImpl {
        return getKoin().get(qualifier = org.koin.core.qualifier.named("WeatherRepository"))
    }
}
