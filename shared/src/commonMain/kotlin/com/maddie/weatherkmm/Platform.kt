package com.maddie.weatherkmm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform