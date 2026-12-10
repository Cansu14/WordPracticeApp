package com.example.wordpracticeapp

import androidx.compose.ui.window.ComposeUIViewController
import platform.UIKit.UIViewController
import com.example.wordpracticeapp.data.bootstrap.initializeWordPractice
fun MainViewController() = ComposeUIViewController {
fun MainViewController(): UIViewController {
    App()
    return ComposeUIViewController { App() }
}
