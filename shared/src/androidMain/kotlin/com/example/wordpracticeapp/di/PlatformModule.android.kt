package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.data.local.EncryptedPrefsStringStore
import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.data.notifications.AndroidPracticeNotificationScheduler
import com.example.wordpracticeapp.domain.notifications.PracticeNotificationScheduler
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<SecureStringStore> {
        EncryptedPrefsStringStore(androidContext().applicationContext)
    }
    single<PracticeNotificationScheduler> {
        AndroidPracticeNotificationScheduler(androidContext().applicationContext)
    }
}