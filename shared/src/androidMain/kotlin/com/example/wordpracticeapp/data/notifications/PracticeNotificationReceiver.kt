package com.example.wordpracticeapp.data.notifications

import android.app.AlarmManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class PracticeNotificationReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent == null) return
        val title = intent.getStringExtra(AndroidPracticeNotificationScheduler.EXTRA_TITLE).orEmpty()
        val body = intent.getStringExtra(AndroidPracticeNotificationScheduler.EXTRA_BODY).orEmpty()
        if (title.isEmpty() || body.isEmpty()) return
        val term = intent.getStringExtra(AndroidPracticeNotificationScheduler.EXTRA_TERM)
        val progress = intent.getStringExtra(AndroidPracticeNotificationScheduler.EXTRA_PROGRESS)
        val id = intent.getIntExtra(
            AndroidPracticeNotificationScheduler.EXTRA_NOTIFICATION_ID,
            AndroidPracticeNotificationScheduler.NOTIFY_PRACTICE,
        )
        val notification = AndroidPracticeNotificationScheduler.buildNotification(
            context = context,
            title = title,
            body = body,
            term = term,
            progressLabel = progress,
        )
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(id, notification)
        rescheduleSameTimeTomorrow(context, intent)
    }

    private fun rescheduleSameTimeTomorrow(context: Context, original: Intent) {
        val hour = when (original.action) {
            AndroidPracticeNotificationScheduler.ACTION_WOTD -> 9
            else -> 18
        }
        val request = when (original.action) {
            AndroidPracticeNotificationScheduler.ACTION_WOTD -> 2001
            else -> 2002
        }
        val pending = PendingIntent.getBroadcast(
            context,
            request,
            Intent(original),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val triggerAt = AndroidPracticeNotificationScheduler.nextTriggerMillis(hour, 0)
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        } else {
            @Suppress("DEPRECATION")
            alarmManager.set(AlarmManager.RTC_WAKEUP, triggerAt, pending)
        }
    }
}
