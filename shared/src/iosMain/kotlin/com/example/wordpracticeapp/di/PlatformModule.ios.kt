package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.data.local.KeychainStringStore
import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.data.notifications.IosPracticeNotificationScheduler
import com.example.wordpracticeapp.domain.notifications.PracticeNotificationScheduler
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<SecureStringStore> { KeychainStringStore() }
    single<PracticeNotificationScheduler> { IosPracticeNotificationScheduler() }
}