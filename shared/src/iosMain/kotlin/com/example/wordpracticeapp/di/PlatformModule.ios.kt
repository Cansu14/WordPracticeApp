package com.example.wordpracticeapp.di

import com.example.wordpracticeapp.data.local.KeychainStringStore
import com.example.wordpracticeapp.data.local.SecureStringStore
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<SecureStringStore> { KeychainStringStore() }
}