package com.example.wordpracticeapp.data.demo

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.rpc

internal suspend fun SupabaseClient.ensureDemoUserWordsPreview() {
    postgrest.rpc("ensure_demo_user_words")
}