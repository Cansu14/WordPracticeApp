package com.example.wordpracticeapp.data.bootstrap

import android.content.Context
import com.example.wordpracticeapp.di.initWordPracticeKoin
import io.github.jan.supabase.SupabaseClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.mp.KoinPlatform

fun initializeWordPractice(context: Context) {
    initWordPracticeKoin {
        androidContext(context.applicationContext)
    }
    warmUpSupabaseClient()
}

private fun warmUpSupabaseClient() {
    CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
        runCatching { KoinPlatform.getKoin().get<SupabaseClient>() }
    }
}