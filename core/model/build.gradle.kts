// core/model/build.gradle.kts
plugins {
    // 1. 申请 Android Library 插件的功能 (使用 libs.versions.toml 中的别名)
    alias(libs.plugins.android.library)

    // 2. 申请 Kotlin Android 插件 (启用 Kotlin 编译)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.kyle.model"
    // 保持您的编译设置
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // 纯 Kotlin 模块，不需要 AndroidX 依赖
}