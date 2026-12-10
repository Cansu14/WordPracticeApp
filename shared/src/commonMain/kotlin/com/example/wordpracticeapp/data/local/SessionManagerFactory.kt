package com.example.wordpracticeapp.data.local

import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.SettingsSessionManager

internal fun sessionManagerFor(store: SecureStringStore): SessionManager =
    SettingsSessionManager(settings = StringSettings(store))