
import org.gradlex.javamodule.dependencies.initialization.JavaModulesExtension
import org.gradlex.javamodule.dependencies.initialization.RootPluginsExtension

plugins {
    id("org.gradlex.java-module-dependencies")
    id("com.arcx.gradle.feature.build-cache")
    id("com.arcx.gradle.feature.repositories")
    id("com.arcx.gradle.report.develocity")
}

configure<RootPluginsExtension> {
    // Global plugins, that are applied to the "root project" instead of "settings".
    // Having this here, we do not require a "build.gradle.kts" in the repository roots.
    id("com.arcx.gradle.base.lifecycle")
    id("com.arcx.gradle.feature.rust.root")
    id("com.arcx.gradle.feature.versioning")
    id("com.arcx.gradle.check.spotless")
    id("com.arcx.gradle.check.spotless-kotlin")
    id("com.arcx.gradle.check.spotless-markdown")
    id("com.arcx.gradle.check.spotless-misc")
    id("com.arcx.gradle.check.spotless-yaml")
}

// Allow projects inside a build to be addressed by dependency coordinates notation.
// https://docs.gradle.org/current/userguide/composite_builds.html#included_build_declaring_substitutions
// Some functionality of the 'java-module-dependencies' plugin relies on this.
includeBuild(".")

@Suppress("UnstableApiUsage")
configure<JavaModulesExtension> {
    if (layout.rootDirectory.dir("gradle/aggregation").asFile.isDirectory) {
        // Project to aggregate code coverage data for the whole repository into one report
        module("gradle/aggregation") {
            plugin("java")
            plugin("com.arcx.gradle.base.jpms-modules")
        }
    }
    if (layout.rootDirectory.dir("arcx-dependency-versions").asFile.isDirectory) {
        // "BOM" with versions of 3rd party dependencies
        versions("arcx-dependency-versions")
    }
}
