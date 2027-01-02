import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

kotlin {
    jvm {
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
                }
            }
        }
        withJava()
    }

    sourceSets {
        val jvmMain by getting {
            // Markdown renderer shared with the Android app.
            kotlin.srcDir(rootProject.file("shared-markdown-ui/src"))
            dependencies {
                implementation(project(":git-core"))
                implementation(project(":chrome-shell"))
                implementation(project(":shared-data"))
                implementation(compose.desktop.currentOs)
                implementation(compose.material3)
                implementation(compose.materialIconsExtended)
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.8.1")

                // JGit for desktop
                implementation("org.eclipse.jgit:org.eclipse.jgit:5.13.3.202401111512-r")
                implementation("org.eclipse.jgit:org.eclipse.jgit.ssh.apache:5.13.3.202401111512-r") {
                    exclude(group = "org.apache.sshd", module = "sshd-osgi")
                }
                implementation("org.eclipse.jgit:org.eclipse.jgit.gpg.bc:5.13.3.202401111512-r")
                // JSON for GitHub/GitLab REST clients (same as Android)
                implementation("org.json:json:20240303")
            }
        }
    }
}

// Match Java compile target
tasks.withType<JavaCompile> {
    sourceCompatibility = "17"
    targetCompatibility = "17"
}

compose.desktop {
    application {
        mainClass = "QuickGitNEXT"
        // CI stamps version via -Pquickgitnext.version (and sed on packageVersion)
        val appVer = (project.findProperty("quickgitnext.version") as String?) ?: "2.0.0"
        jvmArgs += listOf(
            "-Dquickgitnext.version=$appVer",
            // Allow setting awtAppClassName so Linux does not show MainKt in the dock
            "--add-opens=java.desktop/sun.awt=ALL-UNNAMED",
            "--add-opens=java.desktop/sun.awt.X11=ALL-UNNAMED",
            "--add-opens=java.desktop/sun.awt.wl=ALL-UNNAMED",
        )

        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb, TargetFormat.Rpm, TargetFormat.AppImage)
            // Distinct from the Rust app (package "quickgitnext" / install dir QuickGitNEXT)
            // so both can be installed side-by-side on Windows and Linux.
            packageName = "QuickGitNEXT-jvm"
            packageVersion = appVer
            description = "QuickGitNEXT Kotlin/JVM desktop Git client (Compose Multiplatform)"
            copyright = "© 2025–2027 QuickGitNEXT"
            vendor = "QuickGitNEXT"

            // jlink strips the JRE aggressively; JGit / Apache SSHD / networking touch
            // management, naming, and crypto APIs. Without these modules the .deb crashes
            // at runtime with NoClassDefFoundError: javax/management/MalformedObjectNameException
            // (and similar for SSL / HTTPS).
            modules(
                "java.base",
                "java.desktop",
                "java.logging",
                "java.management",
                "java.naming",
                "java.net.http",
                "java.prefs",
                "java.security.jgss",
                "java.security.sasl",
                "java.sql",
                "java.xml",
                "jdk.crypto.ec",
                "jdk.unsupported",
                "jdk.unsupported.desktop",
            )

            linux {
                iconFile.set(project.file("src/jvmMain/resources/icon.png"))
                debMaintainer = "quickgitnext@users.noreply.github.com"
                menuGroup = "Development"
                appCategory = "Development"
<<<<<<< HEAD
                // Debian/RPM package identifiers must be lowercase. The CI staging
                // step restores the branded .desktop display name after jpackage.
                packageName = "quickgitnext-jvm"
=======
                // .desktop Name shown in app menus — distinct from the Rust binary.
                packageName = "QuickGitNEXT-jvm"
>>>>>>> 008b1bef0f80123d65119e5ba1b91160d7237a93
            }

            windows {
                // Install under Program Files\QuickGitNEXT-jvm (Rust uses Program Files\QuickGitNEXT).
                // packageName above drives the default MSI install directory.
                menuGroup = "QuickGitNEXT-jvm"
                // Unique product upgrade GUID — must NOT match any Rust installer product code.
                upgradeUuid = "b7e4c2a1-9f38-4d6e-8c15-2a9f0e7d4b63"
                // Desktop shortcut (checked by default in the MSI)
                shortcut = true
                // Start Menu entry under menuGroup
                menu = true
                dirChooser = true
                perUserInstall = false
                // Windows installer / taskbar require .ico (PNG falls back to the Java penguin)
                iconFile.set(project.file("src/jvmMain/resources/icon.ico"))
            }

            macOS {
                // Distinct from any future Rust mac bundle id
                bundleID = "com.quickgitnext.jvm.desktop"
                packageName = "QuickGitNEXT-jvm"
            }
        }
    }
}
