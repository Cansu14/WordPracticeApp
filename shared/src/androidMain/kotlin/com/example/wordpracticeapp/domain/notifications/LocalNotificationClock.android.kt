package com.example.wordpracticeapp.domain.notifications

import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

actual object LocalNotificationClock {
    actual fun upcomingDailyFires(hour: Int, minute: Int, count: Int): List<LocalNotificationFireSlot> {
        if (count <= 0) return emptyList()
        val now = Calendar.getInstance()
        val first = now.clone() as Calendar
        first.set(Calendar.HOUR_OF_DAY, hour)
        first.set(Calendar.MINUTE, minute)
        first.set(Calendar.SECOND, 0)
        first.set(Calendar.MILLISECOND, 0)
        if (!first.after(now)) {
            first.add(Calendar.DAY_OF_YEAR, 1)
        }
        val utc = TimeZone.getTimeZone("UTC")
        return List(count) { offset ->
            val fire = first.clone() as Calendar
            fire.add(Calendar.DAY_OF_YEAR, offset)
            val utcCal = Calendar.getInstance(utc).apply { timeInMillis = fire.timeInMillis }
            LocalNotificationFireSlot(
                year = fire.get(Calendar.YEAR),
                month = fire.get(Calendar.MONTH) + 1,
                dayOfMonth = fire.get(Calendar.DAY_OF_MONTH),
                hour = hour,
                minute = minute,
                utcPracticeDate = String.format(
                    Locale.US,
                    "%04d-%02d-%02d",
                    utcCal.get(Calendar.YEAR),
                    utcCal.get(Calendar.MONTH) + 1,
                    utcCal.get(Calendar.DAY_OF_MONTH),
                ),
            )
        }
    }
}
