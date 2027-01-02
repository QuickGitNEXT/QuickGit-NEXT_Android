pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") }
    }
    plugins {
        id("org.jetbrains.kotlin.multiplatform") version "2.1.10"
        id("org.jetbrains.kotlin.jvm") version "2.1.10"
        id("org.jetbrains.kotlin.android") version "2.1.10"
        id("org.jetbrains.kotlin.plugin.compose") version "2.1.10"
        id("org.jetbrains.compose") version "1.7.3"
        id("com.android.application") version "8.7.2"
        id("com.android.library") version "8.7.2"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://repo.eclipse.org/content/groups/releases/") }
        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") }
    }
}

rootProject.name = "QuickGitNEXT-jvm"

// Android
include(":app")
include(":wear")
// Desktop
include(":desktop")
// Shared
include(":git-core")
include(":chrome-shell")
include(":shared-data")
