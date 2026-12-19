package com.example.wordpracticeapp.data.auth

import com.example.wordpracticeapp.domain.auth.AuthSessionRestoredNotifier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseInternal
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.handleDeeplinks
import io.github.jan.supabase.auth.parseFragmentAndImportSession
import org.koin.mp.KoinPlatform
import platform.Foundation.NSURL

fun handleWordPracticeAuthUrl(url: NSURL) {
    val koin = runCatching { KoinPlatform.getKoin() }.getOrNull() ?: return
    val client = runCatching { koin.get<SupabaseClient>() }.getOrNull() ?: return
    val notifier = runCatching { koin.get<AuthSessionRestoredNotifier>() }.getOrNull() ?: return
    client.handleDeeplinks(
        url = url,
        onSessionSuccess = { notifier.notifySessionRestored() },
    )
    importSessionFromQueryIfNeeded(client, url, notifier)
}

@OptIn(SupabaseInternal::class)
private fun importSessionFromQueryIfNeeded(
    client: SupabaseClient,
    url: NSURL,
    notifier: AuthSessionRestoredNotifier,
) {
    val scheme = url.scheme
    val host = url.host
    if (scheme != AuthDeepLink.SCHEME || host != AuthDeepLink.HOST) return
    if (!url.fragment.isNullOrBlank()) return
    if (client.auth.currentSessionOrNull() != null) {
        notifier.notifySessionRestored()
        return
    }
    val query = url.query?.takeIf { it.contains("access_token") } ?: return
    client.auth.parseFragmentAndImportSession(query) { session ->
        if (session != null) notifier.notifySessionRestored()
    }
}
