plugins {
    id("android-library-convention")
}

android {
    namespace = "com.example.demo.core.design"
}

dependencies {
    // Compose UI
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.material3)
    implementation(libs.compose.material.icons)
}
