package com.example.wordpracticeapp.data.notifications

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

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
        // One-shot alarms only — do not reschedule with a stale baked-in WOTD term.
        // Horizon is rebuilt when Home/Profile syncs notifications.
    }
}
