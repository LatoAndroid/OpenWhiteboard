// feature/auth/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kapt)
}

android {
    namespace = "com.kyle.setting"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
    buildFeatures { compose = true }
}

dependencies {
    // 内部 Core 模块
    implementation(project(":core:designsystem"))
    implementation(project(":core:data"))
    implementation(project(":core:model"))

    // Compose & Hilt
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.lifecycle.runtime.ktx) // ViewModel 需要

    implementation(libs.hilt.navigation.compose) // Hilt ViewModel for Compose

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}