package com.maddie.weatherkmm

class MacosPlatform : Platform {
    override val name: String = "macOS"
}

actual fun getPlatform(): Platform = MacosPlatform()

