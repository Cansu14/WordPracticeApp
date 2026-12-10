package com.example.wordpracticeapp

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual fun deviceLanguageCode(): String? = java.util.Locale.getDefault().language
