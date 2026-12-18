package com.example.wordpracticeapp.data.notifications

import android.app.AlarmManager
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.wordpracticeapp.domain.notifications.PracticeNotificationScheduler
import java.util.Calendar

internal class AndroidPracticeNotificationScheduler(
    private val context: Context,
) : PracticeNotificationScheduler {

    override fun cancelAll() {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        alarmManager.cancel(pendingIntent(ACTION_WOTD, REQUEST_WOTD))
        alarmManager.cancel(pendingIntent(ACTION_PRACTICE, REQUEST_PRACTICE))
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(NOTIFY_WOTD)
        manager.cancel(NOTIFY_PRACTICE)
    }

    override fun scheduleWordOfTheDay(term: String, title: String, body: String) {
        ensureChannel()
        val extras = Intent(context, PracticeNotificationReceiver::class.java).apply {
            action = ACTION_WOTD
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_BODY, body)
            putExtra(EXTRA_TERM, term) // word only — never a translation
            putExtra(EXTRA_NOTIFICATION_ID, NOTIFY_WOTD)
        }
        scheduleDaily(hour = WOTD_HOUR, minute = 0, request = REQUEST_WOTD, intent = extras)
    }

    override fun schedulePracticeReminder(title: String, body: String, progressLabel: String) {
        ensureChannel()
        val extras = Intent(context, PracticeNotificationReceiver::class.java).apply {
            action = ACTION_PRACTICE
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_BODY, body)
            putExtra(EXTRA_PROGRESS, progressLabel)
            putExtra(EXTRA_NOTIFICATION_ID, NOTIFY_PRACTICE)
        }
        scheduleDaily(hour = PRACTICE_HOUR, minute = 0, request = REQUEST_PRACTICE, intent = extras)
    }

    private fun scheduleDaily(hour: Int, minute: Int, request: Int, intent: Intent) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val triggerAt = nextTriggerMillis(hour, minute)
        val pending = PendingIntent.getBroadcast(
            context,
            request,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        } else {
            @Suppress("DEPRECATION")
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        }
    }

    private fun pendingIntent(action: String, request: Int): PendingIntent {
        val intent = Intent(context, PracticeNotificationReceiver::class.java).setAction(action)
        return PendingIntent.getBroadcast(
            context,
            request,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
    }

    private fun ensureChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT),
        )
    }

    companion object {
        const val CHANNEL_ID = "practice_reminders"
        private const val CHANNEL_NAME = "Practice reminders"
        const val ACTION_WOTD = "com.example.wordpracticeapp.NOTIFY_WOTD"
        const val ACTION_PRACTICE = "com.example.wordpracticeapp.NOTIFY_PRACTICE"
        const val EXTRA_TITLE = "title"
        const val EXTRA_BODY = "body"
        const val EXTRA_TERM = "term"
        const val EXTRA_PROGRESS = "progress"
        const val EXTRA_NOTIFICATION_ID = "notification_id"
        const val NOTIFY_WOTD = 1001
        const val NOTIFY_PRACTICE = 1002
        private const val REQUEST_WOTD = 2001
        private const val REQUEST_PRACTICE = 2002
        private const val WOTD_HOUR = 9
        private const val PRACTICE_HOUR = 18

        fun nextTriggerMillis(hour: Int, minute: Int, now: Calendar = Calendar.getInstance()): Long {
            val target = now.clone() as Calendar
            target.set(Calendar.HOUR_OF_DAY, hour)
            target.set(Calendar.MINUTE, minute)
            target.set(Calendar.SECOND, 0)
            target.set(Calendar.MILLISECOND, 0)
            if (!target.after(now)) {
                target.add(Calendar.DAY_OF_YEAR, 1)
            }
            return target.timeInMillis
        }

        fun buildNotification(
            context: Context,
            title: String,
            body: String,
            term: String?,
            progressLabel: String?,
        ): Notification {
            ensureChannelStatic(context)
            val launch = context.packageManager.getLaunchIntentForPackage(context.packageName)
            val contentIntent = PendingIntent.getActivity(
                context,
                0,
                launch,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            val contentText = when {
                !term.isNullOrBlank() -> "$body\n$term"
                !progressLabel.isNullOrBlank() -> "$body\n$progressLabel"
                else -> body
            }
            val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Notification.Builder(context, CHANNEL_ID)
            } else {
                @Suppress("DEPRECATION")
                Notification.Builder(context)
            }
            return builder
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(title)
                .setContentText(contentText)
                .setStyle(Notification.BigTextStyle().bigText(contentText))
                .setContentIntent(contentIntent)
                .setAutoCancel(true)
                .build()
        }

        private fun ensureChannelStatic(context: Context) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT),
            )
        }
    }
}
