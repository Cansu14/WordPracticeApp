package com.example.wordpracticeapp.data.auth

import android.content.Intent
import android.net.Uri
import com.example.wordpracticeapp.domain.auth.AuthSessionRestoredNotifier
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.annotations.SupabaseInternal
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.handleDeeplinks
import io.github.jan.supabase.auth.parseFragmentAndImportSession
import org.koin.mp.KoinPlatform

fun handleWordPracticeAuthIntent(intent: Intent?) {
    if (intent == null) return
    val koin = runCatching { KoinPlatform.getKoin() }.getOrNull() ?: return
    val client = runCatching { koin.get<SupabaseClient>() }.getOrNull() ?: return
    val notifier = runCatching { koin.get<AuthSessionRestoredNotifier>() }.getOrNull() ?: return
    client.handleDeeplinks(
        intent = intent,
        onSessionSuccess = { notifier.notifySessionRestored() },
    )
    // Browsers sometimes drop the hash on custom-scheme redirects; also try query tokens.
    importSessionFromQueryIfNeeded(client, intent.data, notifier)
}

@OptIn(SupabaseInternal::class)
private fun importSessionFromQueryIfNeeded(
    client: SupabaseClient,
    data: Uri?,
    notifier: AuthSessionRestoredNotifier,
) {
    if (data == null) return
    if (data.scheme != AuthDeepLink.SCHEME || data.host != AuthDeepLink.HOST) return
    if (!data.fragment.isNullOrBlank()) return
    if (client.auth.currentSessionOrNull() != null) {
        notifier.notifySessionRestored()
        return
    }
    val query = data.encodedQuery?.takeIf { it.contains("access_token") } ?: return
    client.auth.parseFragmentAndImportSession(query) { session ->
        if (session != null) notifier.notifySessionRestored()
    }
}
