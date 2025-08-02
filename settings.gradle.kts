plugins {
    id("com.arcx.gradle.build") version "0.0.0"
    `kotlin-dsl` apply false
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement { repositories { gradlePluginPortal() } }

