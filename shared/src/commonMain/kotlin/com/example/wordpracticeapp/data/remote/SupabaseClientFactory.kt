package com.example.wordpracticeapp.data.remote

import com.example.wordpracticeapp.data.local.MemoryStringStore
import com.example.wordpracticeapp.data.local.StringSettings
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.SettingsCodeVerifierCache
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

internal fun createWordPracticeSupabaseClient(
    sessionManager: SessionManager,
    url: String = SupabaseLocalConfig.URL,
    anonKey: String = SupabaseLocalConfig.ANON_KEY,
): SupabaseClient {
    require(url.isNotBlank() && anonKey.isNotBlank()) {
        "Missing supabase.url / supabase.anonKey in local.properties (see local.properties.example)."
    }
    require(!anonKey.contains("service_role", ignoreCase = true)) {
        "service_role keys are not allowed in the app"
    }
    return createSupabaseClient(
        supabaseUrl = url,
        supabaseKey = anonKey,
    ) {
        install(Auth) {
            this.sessionManager = sessionManager
            this.codeVerifierCache = SettingsCodeVerifierCache(StringSettings(MemoryStringStore()))
            autoLoadFromStorage = true
            autoSaveToStorage = true
            alwaysAutoRefresh = true
        }
        install(Postgrest)
    }
}