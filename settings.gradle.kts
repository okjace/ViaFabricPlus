pluginManagement {
    includeBuild("build-logic")

    repositories {
        gradlePluginPortal()
        maven("https://maven.fabricmc.net/")
    }
}

plugins {
    id("base.fabric_settings")
}

dependencyResolutionManagement {
    repositories {
        maven("https://repo.viaversion.com")
        maven("https://maven.terraformersmc.com/releases")
        mavenLocal() // Uncomment during Minecraft updates for preview VV/VB builds
    }
}

rootProject.name = "viafabricplus"

include("viafabricplus-api")

// Jace OneClient build: Maven Central sometimes turns GitHub's runners away (HTTP 429),
// so its files come from Google's copy of Maven Central instead.
gradle.beforeProject {
    listOf(buildscript.repositories, repositories).forEach { repos ->
        repos.withType<MavenArtifactRepository>().configureEach {
            if (url.toString().startsWith("https://repo.maven.apache.org/maven2")) {
                setUrl("https://maven-central.storage-download.googleapis.com/maven2/")
            }
        }
    }
}
