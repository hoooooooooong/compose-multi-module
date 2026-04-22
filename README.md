# Compose Multi-Module Demo

一个基于 Jetpack Compose 的 Android 多模块项目示例，展示现代化的 Android 架构设计与最佳实践。

## 项目结构

```
compose-multi-module-demo/
├── app/                        # 应用入口模块
├── core/
│   ├── common/                 # 通用工具（Dispatcher、Result 封装）
│   ├── design/                 # 主题、颜色、字体、通用组件
│   ├── navigation/             # 导航路由定义
│   ├── network/                # 网络层（OkHttp、Retrofit、Json 配置）
│   └── data/                   # 数据层（API 接口、Repository、Model）
├── feature/
│   ├── home/                   # 首页功能
│   └── profile/                # 个人资料功能
└── buildSrc/                   # 构建约定插件（统一 SDK 版本、JVM Target 等）
```

## 技术栈

| 类别 | 技术 |
|------|------|
| UI | Jetpack Compose + Material 3 |
| 导航 | Navigation Compose |
| 依赖注入 | Hilt |
| 网络请求 | Retrofit + OkHttp |
| 序列化 | Kotlinx Serialization |
| 图片加载 | Coil 3 |
| 构建管理 | Version Catalog + Convention Plugins |

## 环境要求

- JDK 17
- Android SDK compileSdk 35
- Android Gradle Plugin 8.10.1
- Kotlin 2.1.20

## 构建

```bash
# Debug 构建
./gradlew assembleDebug

# Release 构建
./gradlew assembleRelease

# 清理并构建
./gradlew clean assembleDebug
```

## 约定插件

项目通过 `buildSrc` 提供三个约定插件，统一管理构建配置：

- **android-application-convention** — App 模块约定
- **android-library-convention** — 库模块约定
- **android-feature-convention** — Feature 模块约定（基于库模块约定）

所有模块共享 `ProjectConfig` 中定义的 SDK 版本和 JVM Target。
