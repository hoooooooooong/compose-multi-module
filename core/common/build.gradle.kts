plugins {
    id("android-library-convention")
}

android {
    namespace = "com.example.demo.core.common"
}

dependencies {
    // core:common 是最底层的模块，尽量少依赖
    implementation(libs.core.ktx)
    implementation(libs.javax.inject)

    // Coroutines - 使用 BOM 管理版本
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.runtime)
}
