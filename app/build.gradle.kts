plugins {
    id("android-application-convention")
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
}

android {
    namespace = "com.example.demo"
}

dependencies {
    // ========== 项目内部模块 ==========
    // App 模块是组装层，依赖所有 Feature 和 Core 模块
    implementation(project(":core:common"))
    implementation(project(":core:design"))
    implementation(project(":core:navigation"))
    implementation(project(":core:network"))
    implementation(project(":core:data"))
    implementation(project(":feature:home"))
    implementation(project(":feature:profile"))

    // ========== Compose ==========
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.material3)
    implementation(libs.compose.material.icons)
    debugImplementation(libs.compose.ui.tooling)

    // ========== AndroidX ==========
    implementation(libs.core.ktx)
    implementation(libs.activity.compose)
    implementation(libs.navigation.compose)

    // ========== Hilt ==========
    implementation(libs.hilt.android)
    ksp(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    // ========== Coil ==========
    implementation(libs.coil.compose)
}
