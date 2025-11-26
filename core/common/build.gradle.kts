// core/common/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    // 如果 common 模块中有需要注入的基类或工具，也需要 Hilt 和 Kapt
    // alias(libs.plugins.hilt)
    // alias(libs.plugins.kapt)
}

android {
    // 🚀 最佳实践：此处设置的 namespace 应该与代码文件的 package 名称一致
    namespace = "com.kyle.common"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // Coroutines
    implementation(libs.coroutines.core)
    implementation(libs.coroutines.android)

    // Lifecycle (用于定义 BaseViewModel)
    implementation(libs.androidx.lifecycle.runtime.ktx)

    // Hilt (如果用于 BaseViewModel 的注入)
    // implementation(libs.hilt.android)
}