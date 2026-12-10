package com.example.wordpracticeapp.data.bootstrap

import android.content.Context
import com.example.wordpracticeapp.di.initWordPracticeKoin
import org.koin.android.ext.koin.androidContext

fun initializeWordPractice(context: Context) {
    initWordPracticeKoin {
        androidContext(context.applicationContext)
    }
}