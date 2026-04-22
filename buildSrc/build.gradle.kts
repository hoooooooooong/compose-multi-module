// buildSrc 自身的构建配置
// 这里使用 buildSrc 来编写约定插件，统一管理所有模块的构建配置
plugins {
    `kotlin-dsl`
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

// buildSrc 的 implementation 依赖会出现在整个项目的 classpath 中
// 所以根 build.gradle.kts 中引用这些插件时不需要再声明版本
dependencies {
    implementation("com.android.tools.build:gradle:8.10.1")
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.1.20")
    implementation("org.jetbrains.kotlin:kotlin-serialization:2.1.20")
    implementation("org.jetbrains.kotlin:compose-compiler-gradle-plugin:2.1.20")
    implementation("com.google.dagger:hilt-android-gradle-plugin:2.56.1")
    implementation("com.google.devtools.ksp:com.google.devtools.ksp.gradle.plugin:2.1.20-1.0.32")
}

// buildSrc 自身编译也统一使用 Java 17，避免 JVM target 警告
tasks.withType(org.jetbrains.kotlin.gradle.tasks.KotlinCompile::class.java).configureEach {
    kotlinOptions.jvmTarget = "17"
}
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
