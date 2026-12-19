package com.example.wordpracticeapp.data.auth

/**
 * Custom-scheme callback used as Supabase Auth `redirect_to` after email confirm.
 * Must be listed under Dashboard → Authentication → URL Configuration → Redirect URLs.
 */
internal object AuthDeepLink {
    const val SCHEME = "vocabee"
    const val HOST = "auth-callback"
    const val REDIRECT_URL = "$SCHEME://$HOST"
}
