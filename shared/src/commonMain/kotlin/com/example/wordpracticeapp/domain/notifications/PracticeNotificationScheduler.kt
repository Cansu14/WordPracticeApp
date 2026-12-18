package com.example.wordpracticeapp.domain.notifications

/**
 * Platform local notifications (Android AlarmManager / iOS UNUserNotificationCenter).
 * Copy is resolved in presentation and passed in — never includes translations.
 */
interface PracticeNotificationScheduler {
    fun cancelAll()

    fun scheduleWordOfTheDay(
        term: String,
        title: String,
        body: String,
    )

    fun schedulePracticeReminder(
        title: String,
        body: String,
        progressLabel: String,
    )
}
