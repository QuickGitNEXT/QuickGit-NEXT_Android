pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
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
