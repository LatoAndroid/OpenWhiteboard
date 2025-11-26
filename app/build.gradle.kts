// app/build.gradle.kts
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kapt)
}

android {
    namespace = "com.kyle.openwhiteboard"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.kyle.openwhiteboard"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures { compose = true }
}

dependencies {
    // 内部模块组装 (Internal Modules)
    implementation(project(":core:model"))
    implementation(project(":core:designsystem"))
    implementation(project(":feature:splash"))
    implementation(project(":feature:auth"))
    implementation(project(":feature:home"))

    // Compose Host & Navigation
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.navigation.compose)

    // Hilt Setup
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    // 图片加载
//    implementation(libs.coil.compose)
}