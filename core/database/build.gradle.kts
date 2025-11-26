// core/database/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kapt) // Room 编译需要 Kapt
    alias(libs.plugins.hilt) // 数据库 Hilt Module 需要
}

android {
    namespace = "com.kyle.database"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // 内部依赖: Room 实体需要访问数据模型
    implementation(project(":core:model"))

    // Room 依赖
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    kapt(libs.room.compiler) // 编译器必须使用 kapt

    // Hilt (用于 Database Module 注入)
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    // Coroutines (用于 Room 挂起函数)
    implementation(libs.coroutines.core)
}