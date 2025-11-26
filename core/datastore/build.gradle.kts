// core/datastore/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kapt)
}

android {
    namespace = "com.kyle.datastore"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // DataStore & Coroutines
    implementation(libs.datastore.preferences)
    implementation(libs.coroutines.core)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}