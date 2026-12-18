package com.example.wordpracticeapp.presentation.root

/**
 * Root graph. Login ⇄ Register, then main tabs. Nested flows (add word, practice gameplay, …)
 * hide the bottom bar via [showsBottomBar].
 */
object AppRoute {
    const val Login = "login"
    const val Register = "register"
    const val Home = "home"
    const val Words = "words"
    const val Practice = "practice"
    const val FilterCards = "filter_cards"
    const val PracticeSession = "practice_session"
    const val PracticeMultipleChoice = "practice_multiple_choice"
    const val PracticeWriting = "practice_writing"
    const val PracticeCardOnly = "practice_card_only"
    const val PracticeResult = "practice_result"
    const val EditCategories = "edit_categories"
    const val AddWord = "add_word"
    const val Profile = "profile"

    /** Tab bar only on the four main tabs — never on auth or nested flows. */
    fun showsBottomBar(route: String?): Boolean = when (route) {
        Home, Words, Practice, Profile -> true
        else -> false
    }
}