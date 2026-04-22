pluginManagement {
    includeBuild("build-logic") // Keeps our convention plugins linked
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

plugins {
    // Put this back! It manages your Java toolchains
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "ModernAndroidStarterKit"

include(":app")
include(":core:common")
include(":core:data")
include(":core:domain")
include(":core:ui")