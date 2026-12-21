package com.example.wordpracticeapp.domain.notifications

/**
 * Platform local notifications (Android AlarmManager / iOS UNUserNotificationCenter).
 * Copy is resolved in presentation and passed in — never includes translations.
 * WOTD slots are one-shot per calendar day so the baked-in term matches that day's server WOTD.
 */
interface PracticeNotificationScheduler {
    fun cancelAll()

    fun scheduleWordOfTheDayAt(
        id: String,
        term: String,
        title: String,
        body: String,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    )

    fun schedulePracticeReminderAt(
        title: String,
        body: String,
        progressLabel: String,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    )
}
