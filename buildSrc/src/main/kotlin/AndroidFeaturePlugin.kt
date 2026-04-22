import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/**
 * Feature 模块约定插件
 *
 * 用法：在 feature/xxx 的 build.gradle.kts 中
 *   plugins { id("android-feature-convention") }
 *
 * 与 AndroidLibraryPlugin 类似，但 Feature 模块通常需要 Hilt
 * 自动添加 Hilt 相关配置
 */
class AndroidFeaturePlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            // 先应用 Library 约定插件
            pluginManager.apply("android-library-convention")

            // Feature 模块特有的配置
            extensions.configure<LibraryExtension> {
                // 如有需要，可以在这里添加 Feature 模块特有的配置
                // 例如：资源前缀、ProGuard 规则等
            }
        }
    }
}
