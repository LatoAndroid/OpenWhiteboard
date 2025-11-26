// core/network/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt) // 用于 @Module 和 @Provides
    alias(libs.plugins.kapt) // Hilt 编译器
}

android {
    namespace = "com.kyle.network"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // 内部依赖
    implementation(project(":core:model"))

    // Retrofit & OkHttp
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter.gson) // 使用 Gson 转换器 (注意：您也可以考虑使用 kotlinx-serialization)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}