/**
 * 集中管理所有模块的 SDK 版本和配置
 * 所有约定插件都从这里读取配置，确保一致性
 */
object ProjectConfig {
    const val compileSdk = 35
    const val minSdk = 26
    const val targetSdk = 35

    const val applicationId = "com.example.demo"

    const val versionCode = 1
    const val versionName = "1.0.0"

    // JVM 版本
    const val jvmTarget = "17"
}
