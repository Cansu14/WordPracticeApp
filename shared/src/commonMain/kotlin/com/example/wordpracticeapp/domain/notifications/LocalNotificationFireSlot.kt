package com.example.wordpracticeapp.domain.notifications

/**
 * A local-calendar fire time plus the UTC practice date (`YYYY-MM-DD`) at that instant,
 * matching server [utc_practice_date] for Home WOTD.
 */
data class LocalNotificationFireSlot(
    val year: Int,
    val month: Int,
    val dayOfMonth: Int,
    val hour: Int,
    val minute: Int,
    val utcPracticeDate: String,
)

expect object LocalNotificationClock {
    fun upcomingDailyFires(hour: Int, minute: Int, count: Int): List<LocalNotificationFireSlot>
}
