// core/data/build.gradle.kts
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.hilt)
    alias(libs.plugins.kapt)
}

android {
    namespace = "com.kyle.data"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
    }
}

dependencies {
    // 内部依赖: 协调层需要所有底层数据源和数据模型
    implementation(project(":core:model"))
    implementation(project(":core:network"))
    implementation(project(":core:datastore"))
    implementation(project(":core:database")) // 访问 Room DAO
    implementation(project(":core:common"))   // 访问 BaseViewModel 或工具类
    // Room (如果 Repo 需要直接操作 DAO)
    implementation(libs.room.ktx)
    // 注意：Room Database 本身和 Compiler 应放在单独的 :core:database 模块，此处仅为示例

    // Coroutines
    implementation(libs.coroutines.core)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
}