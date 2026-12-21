package com.example.wordpracticeapp.domain.notifications

import platform.Foundation.NSCalendar
import platform.Foundation.NSCalendarUnitDay
import platform.Foundation.NSCalendarUnitHour
import platform.Foundation.NSCalendarUnitMinute
import platform.Foundation.NSCalendarUnitMonth
import platform.Foundation.NSCalendarUnitSecond
import platform.Foundation.NSCalendarUnitYear
import platform.Foundation.NSDate
import platform.Foundation.NSOrderedAscending
import platform.Foundation.NSOrderedSame
import platform.Foundation.NSTimeZone
import platform.Foundation.timeZoneForSecondsFromGMT

actual object LocalNotificationClock {
    actual fun upcomingDailyFires(hour: Int, minute: Int, count: Int): List<LocalNotificationFireSlot> {
        if (count <= 0) return emptyList()
        val calendar = NSCalendar.currentCalendar
        val now = NSDate()
        val unitFlags = NSCalendarUnitYear or NSCalendarUnitMonth or NSCalendarUnitDay or
            NSCalendarUnitHour or NSCalendarUnitMinute or NSCalendarUnitSecond
        val components = calendar.components(unitFlags, fromDate = now)
        components.hour = hour.toLong()
        components.minute = minute.toLong()
        components.second = 0
        var first = calendar.dateFromComponents(components) ?: now
        val order = calendar.compareDate(first, toDate = now, toUnitGranularity = NSCalendarUnitMinute)
        if (order == NSOrderedAscending || order == NSOrderedSame) {
            first = calendar.dateByAddingUnit(
                unit = NSCalendarUnitDay,
                value = 1,
                toDate = first,
                options = 0u,
            ) ?: first
        }
        val utcZone = NSTimeZone.timeZoneForSecondsFromGMT(0)
        return List(count) { offset ->
            val fire = calendar.dateByAddingUnit(
                unit = NSCalendarUnitDay,
                value = offset.toLong(),
                toDate = first,
                options = 0u,
            ) ?: first
            val localParts = calendar.components(unitFlags, fromDate = fire)
            val utcCalendar = NSCalendar(calendarIdentifier = calendar.calendarIdentifier).apply {
                timeZone = utcZone
            }
            val utcParts = utcCalendar.components(unitFlags, fromDate = fire)
            LocalNotificationFireSlot(
                year = localParts.year.toInt(),
                month = localParts.month.toInt(),
                dayOfMonth = localParts.day.toInt(),
                hour = hour,
                minute = minute,
                utcPracticeDate = formatUtcDate(
                    year = utcParts.year.toInt(),
                    month = utcParts.month.toInt(),
                    day = utcParts.day.toInt(),
                ),
            )
        }
    }

    private fun formatUtcDate(year: Int, month: Int, day: Int): String {
        val y = year.toString().padStart(4, '0')
        val m = month.toString().padStart(2, '0')
        val d = day.toString().padStart(2, '0')
        return "$y-$m-$d"
    }
}
