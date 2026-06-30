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
    // 新增这段：把序列化插件注册，apply false代表根项目不启用，子模块按需启用
    plugins {
        id("com.android.application") version "9.2.1"  // 直接写插件 ID 和版本
        id("org.jetbrains.kotlin.plugin.serialization") version "2.3.0"
        // 如果还有其他插件，也这样写
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // 重点新增这一行，放在google、mavenCentral下面
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "AndroidHistoryEchoes"
include(":app")
