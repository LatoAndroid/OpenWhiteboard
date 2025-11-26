// Top-level build file where you can add configuration options common to all sub-projects/modules.
// build.gradle.kts (Project level)
plugins {
    // Android Gradle Plugin
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false

    // Kotlin/Kapt/Compose Plugins
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kapt) apply false // Kapt 用于 Hilt/Room 编译

    // Hilt Plugin
    alias(libs.plugins.hilt) apply false
}