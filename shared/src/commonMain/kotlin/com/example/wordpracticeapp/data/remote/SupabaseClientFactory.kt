package com.example.wordpracticeapp.data.remote

import com.example.wordpracticeapp.data.auth.AuthDeepLink
import com.example.wordpracticeapp.data.local.MemoryStringStore
import com.example.wordpracticeapp.data.local.StringSettings
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.auth.SessionManager
import io.github.jan.supabase.auth.SettingsCodeVerifierCache
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.functions.Functions
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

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
    val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
    }
    return createSupabaseClient(
        supabaseUrl = url,
        supabaseKey = anonKey,
    ) {
        defaultSerializer = KotlinXSerializer(json)
        install(Auth) {
            this.sessionManager = sessionManager
            this.codeVerifierCache = SettingsCodeVerifierCache(StringSettings(MemoryStringStore()))
            scheme = AuthDeepLink.SCHEME
            host = AuthDeepLink.HOST
            autoLoadFromStorage = true
            autoSaveToStorage = true
            alwaysAutoRefresh = true
        }
        install(Postgrest)
        install(Functions)
    }
}