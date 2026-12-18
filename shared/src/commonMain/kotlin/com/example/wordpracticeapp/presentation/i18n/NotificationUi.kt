package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.notifications.PracticeNotificationCopy

fun UiStrings.practiceNotificationCopy(): PracticeNotificationCopy = PracticeNotificationCopy(
    wotdTitle = notificationWotdTitle,
    wotdBody = notificationWotdBody,
    practiceTitle = notificationPracticeTitle,
    practiceBody = notificationPracticeBody,
    practiceProgressFormat = notificationPracticeProgressFormat,
)
