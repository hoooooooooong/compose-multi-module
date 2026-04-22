plugins {
    id("android-library-convention")
}

android {
    namespace = "com.example.demo.core.navigation"
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.navigation.compose)
}
