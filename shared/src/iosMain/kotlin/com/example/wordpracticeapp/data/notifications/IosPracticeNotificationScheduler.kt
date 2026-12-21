package com.example.wordpracticeapp.data.notifications

import com.example.wordpracticeapp.domain.notifications.LocalNotificationClock
import com.example.wordpracticeapp.domain.notifications.PracticeNotificationScheduler
import platform.Foundation.NSCalendar
import platform.Foundation.NSCalendarUnitDay
import platform.Foundation.NSCalendarUnitMonth
import platform.Foundation.NSCalendarUnitYear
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
        val ids = buildList {
            add(LEGACY_ID_WOTD)
            add(ID_PRACTICE)
            addAll(horizonWotdIds())
        }
        center.removePendingNotificationRequestsWithIdentifiers(ids)
        center.removeDeliveredNotificationsWithIdentifiers(ids)
    }

    override fun scheduleWordOfTheDayAt(
        id: String,
        term: String,
        title: String,
        body: String,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    ) {
        // Term only — never append a translation.
        scheduleAt(
            id = id,
            title = title,
            body = "$body\n$term",
            year = year,
            month = month,
            day = day,
            hour = hour,
            minute = minute,
        )
    }

    override fun schedulePracticeReminderAt(
        title: String,
        body: String,
        progressLabel: String,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    ) {
        scheduleAt(
            id = ID_PRACTICE,
            title = title,
            body = "$body\n$progressLabel",
            year = year,
            month = month,
            day = day,
            hour = hour,
            minute = minute,
        )
    }

    private fun scheduleAt(
        id: String,
        title: String,
        body: String,
        year: Int,
        month: Int,
        day: Int,
        hour: Int,
        minute: Int,
    ) {
        val content = UNMutableNotificationContent().apply {
            setTitle(title)
            setBody(body)
            setSound(platform.UserNotifications.UNNotificationSound.defaultSound)
        }
        val components = NSDateComponents().apply {
            setYear(year.toLong())
            setMonth(month.toLong())
            setDay(day.toLong())
            setHour(hour.toLong())
            setMinute(minute.toLong())
            setSecond(0)
        }
        val trigger = UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(
            dateComponents = components,
            repeats = false,
        )
        val request = UNNotificationRequest.requestWithIdentifier(id, content, trigger)
        UNUserNotificationCenter.currentNotificationCenter()
            .addNotificationRequest(request, withCompletionHandler = null)
    }

    private fun horizonWotdIds(): List<String> {
        val upcoming = LocalNotificationClock.upcomingDailyFires(
            hour = WOTD_HOUR,
            minute = 0,
            count = HORIZON_DAYS,
        )
        val dates = upcoming.map { it.utcPracticeDate }.toMutableSet()
        val anchor = upcoming.firstOrNull()?.utcPracticeDate
        if (anchor != null) {
            repeat(HORIZON_DAYS) { offset ->
                dates.add(shiftIsoDate(anchor, -offset - 1))
            }
        }
        return dates.map { "wotd_$it" }
    }

    private fun shiftIsoDate(iso: String, dayDelta: Int): String {
        val parts = iso.split('-')
        if (parts.size != 3) return iso
        val y = parts[0].toIntOrNull() ?: return iso
        val m = parts[1].toIntOrNull() ?: return iso
        val d = parts[2].toIntOrNull() ?: return iso
        val calendar = NSCalendar.currentCalendar
        val components = NSDateComponents().apply {
            setYear(y.toLong())
            setMonth(m.toLong())
            setDay(d.toLong())
            setHour(12)
        }
        val date = calendar.dateFromComponents(components) ?: return iso
        val shifted = calendar.dateByAddingUnit(
            unit = NSCalendarUnitDay,
            value = dayDelta.toLong(),
            toDate = date,
            options = 0u,
        ) ?: return iso
        val out = calendar.components(
            NSCalendarUnitYear or NSCalendarUnitMonth or NSCalendarUnitDay,
            fromDate = shifted,
        )
        val yy = out.year.toInt().toString().padStart(4, '0')
        val mm = out.month.toInt().toString().padStart(2, '0')
        val dd = out.day.toInt().toString().padStart(2, '0')
        return "$yy-$mm-$dd"
    }

    private companion object {
        const val LEGACY_ID_WOTD = "wotd_daily"
        const val ID_PRACTICE = "practice_reminder"
        const val WOTD_HOUR = 9
        const val HORIZON_DAYS = 14
    }
}
