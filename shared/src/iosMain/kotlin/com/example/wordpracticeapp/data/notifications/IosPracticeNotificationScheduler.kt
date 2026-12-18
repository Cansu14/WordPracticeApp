package com.example.wordpracticeapp.data.notifications

import com.example.wordpracticeapp.domain.notifications.PracticeNotificationScheduler
import platform.Foundation.NSDateComponents
import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNUserNotificationCenter

internal class IosPracticeNotificationScheduler : PracticeNotificationScheduler {

    init {
        UNUserNotificationCenter.currentNotificationCenter().requestAuthorizationWithOptions(
            options = UNAuthorizationOptionAlert or UNAuthorizationOptionSound or UNAuthorizationOptionBadge,
            completionHandler = { _, _ -> },
        )
    }

    override fun cancelAll() {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        center.removePendingNotificationRequestsWithIdentifiers(listOf(ID_WOTD, ID_PRACTICE))
        center.removeDeliveredNotificationsWithIdentifiers(listOf(ID_WOTD, ID_PRACTICE))
    }

    override fun scheduleWordOfTheDay(term: String, title: String, body: String) {
        // Term only — never append a translation.
        scheduleDaily(
            id = ID_WOTD,
            title = title,
            body = "$body\n$term",
            hour = WOTD_HOUR,
        )
    }

    override fun schedulePracticeReminder(title: String, body: String, progressLabel: String) {
        scheduleDaily(
            id = ID_PRACTICE,
            title = title,
            body = "$body\n$progressLabel",
            hour = PRACTICE_HOUR,
        )
    }

    private fun scheduleDaily(id: String, title: String, body: String, hour: Int) {
        val content = UNMutableNotificationContent().apply {
            setTitle(title)
            setBody(body)
            setSound(platform.UserNotifications.UNNotificationSound.defaultSound)
        }
        val components = NSDateComponents().apply {
            setHour(hour.toLong())
            setMinute(0)
        }
        val trigger = UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(
            dateComponents = components,
            repeats = true,
        )
        val request = UNNotificationRequest.requestWithIdentifier(id, content, trigger)
        UNUserNotificationCenter.currentNotificationCenter()
            .addNotificationRequest(request, withCompletionHandler = null)
    }

    private companion object {
        const val ID_WOTD = "wotd_daily"
        const val ID_PRACTICE = "practice_reminder"
        const val WOTD_HOUR = 9
        const val PRACTICE_HOUR = 18
    }
}
