import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import java.util.Properties

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinSerialization)
    alias(libs.plugins.roborazzi)
}

compose.resources {
    publicResClass = true
}

abstract class GenerateSupabaseConfigTask : DefaultTask() {
    @get:Input
    abstract val supabaseUrl: Property<String>

    @get:Input
    abstract val supabaseAnonKey: Property<String>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun generate() {
        val url = escapeKotlinString(supabaseUrl.get())
        val anonKey = escapeKotlinString(supabaseAnonKey.get())
        val packageDir = outputDir.get().asFile.resolve("com/example/wordpracticeapp/data/remote")
        packageDir.mkdirs()
        packageDir.resolve("SupabaseLocalConfig.kt").writeText(
            """
            package com.example.wordpracticeapp.data.remote

            internal object SupabaseLocalConfig {
                const val URL: String = "$url"
                const val ANON_KEY: String = "$anonKey"
                val isConfigured: Boolean
                    get() = URL.isNotBlank() && ANON_KEY.isNotBlank()
            }

            """.trimIndent() + "\n",
        )
    }

    private fun escapeKotlinString(value: String): String =
        value
            .replace("\\", "\\\\")
            .replace("\"", "\\\"")
            .replace("$", "\\$")
            .replace("\n", "\\n")
}

val generateSupabaseConfig = tasks.register<GenerateSupabaseConfigTask>("generateSupabaseConfig") {
    supabaseUrl.set(normalizeSupabaseUrl(supabaseUrlProperty()))
    supabaseAnonKey.set(supabaseAnonKeyProperty())
    outputDir.set(layout.buildDirectory.dir("generated/supabaseConfig/kotlin"))
}

kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }
    android {
        namespace = "com.example.wordpracticeapp.shared"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()
        compilerOptions {
            jvmTarget = JvmTarget.JVM_11
        }
        androidResources {
            enable = true
        }
        withHostTest {
            isIncludeAndroidResources = true
        }
        withDeviceTestBuilder {
            sourceSetTreeName = "test"
        }.configure {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }
    sourceSets {
        androidMain.dependencies {
            implementation(libs.compose.uiToolingPreview)
            implementation(libs.compose.uiTooling)
            implementation(libs.ktor.client.okhttp)
            implementation(libs.koin.android)
            implementation(libs.security.crypto)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
        commonMain {
            kotlin.srcDir(generateSupabaseConfig)
            dependencies {
                implementation(libs.compose.runtime)
                implementation(libs.compose.foundation)
                implementation(libs.compose.material3)
                implementation(libs.compose.ui)
                implementation(libs.compose.components.resources)
                implementation(libs.compose.uiToolingPreview)
                implementation(libs.androidx.lifecycle.viewmodelCompose)
                implementation(libs.androidx.lifecycle.runtimeCompose)
                implementation(libs.androidx.navigation.compose)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.serialization.json)
                implementation(project.dependencies.platform(libs.supabase.bom))
                implementation(libs.supabase.auth)
                implementation(libs.supabase.postgrest)
                implementation(libs.supabase.functions)
                implementation(project.dependencies.platform(libs.koin.bom))
                implementation(libs.koin.core)
                implementation(libs.koin.compose)
                implementation(libs.koin.compose.viewmodel)
            }
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            implementation(libs.kotlinx.coroutines.test)
        }
        getByName("androidHostTest").dependencies {
            implementation(libs.robolectric)
            implementation(libs.kotlin.testJunit)
            implementation(libs.compose.uiTestJunit4)
            implementation(libs.compose.uiTestManifest)
            implementation(libs.roborazzi)
            implementation(libs.roborazzi.compose)
            implementation(libs.roborazzi.junitRule)
        }
        getByName("androidDeviceTest").dependencies {
            implementation(libs.androidx.testRunner)
        }
    }
}

roborazzi {
    outputDir.set(file("src/androidHostTest/screenshots"))
}

dependencies {
    androidRuntimeClasspath(libs.compose.uiTooling)
}

private fun localProperty(key: String, envName: String): String {
    val file = rootProject.file("local.properties")
    if (file.exists()) {
        val properties = Properties()
        file.inputStream().use { properties.load(it) }
        properties.getProperty(key)?.takeIf { it.isNotBlank() }?.let { return it }
    }
    return System.getenv(envName).orEmpty()
}

private fun supabaseUrlProperty(): String = localProperty("supabase.url", "SUPABASE_URL")

private fun supabaseAnonKeyProperty(): String {
    val anon = localProperty("supabase.anonKey", "SUPABASE_ANON_KEY")
    if (anon.isNotBlank()) return anon
    return localProperty("supabase.publishableKey", "SUPABASE_PUBLISHABLE_KEY")
}

private fun normalizeSupabaseUrl(raw: String): String {
  return raw.trim()
        .removeSuffix("/")
        .removeSuffix("/rest/v1")
        .removeSuffix("/")
}