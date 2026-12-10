package com.example.wordpracticeapp.domain.language

object DefaultUiLanguage {
    fun forDeviceLocale(deviceLanguageCode: String?): UiLanguage {
        return when (deviceLanguageCode?.lowercase()) {
            "tr" -> UiLanguage.Turkish
            else -> UiLanguage.English
        }
    }
}