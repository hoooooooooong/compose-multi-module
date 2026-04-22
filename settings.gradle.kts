pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ComposeMultiModuleDemo"

// ========== 核心库模块 ==========
include(":core:common")
include(":core:design")
include(":core:navigation")
include(":core:network")
include(":core:data")

// ========== 功能模块 ==========
include(":feature:home")
include(":feature:profile")

// ========== 应用模块 ==========
include(":app")
