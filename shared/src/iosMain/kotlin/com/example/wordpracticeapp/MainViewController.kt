package com.example.wordpracticeapp

import androidx.compose.ui.window.ComposeUIViewController
import com.example.wordpracticeapp.data.bootstrap.initializeWordPractice
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    initializeWordPractice()
    return ComposeUIViewController { App() }
}