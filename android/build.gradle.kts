// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
    // Android Gradle Plugin
    id("com.android.application") version "8.13.1" apply false
    id("com.android.library") version "8.13.1" apply false

    // Kotlin - Compose compiler is included in the main Kotlin plugin
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false

    // REMOVE THIS LINE - it doesn't exist as a separate plugin
    // id("org.jetbrains.kotlin.plugin.compose") version "1.9.22" apply false
}