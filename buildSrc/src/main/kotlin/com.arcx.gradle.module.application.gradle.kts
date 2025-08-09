
plugins {
    id("application")
    id("jacoco")
    id("org.gradlex.java-module-testing")
    id("com.arcx.gradle.base.jpms-modules")
    id("com.arcx.gradle.base.lifecycle")
    id("com.arcx.gradle.base.version")
    id("com.arcx.gradle.check.dependencies")
    id("com.arcx.gradle.check.javac-lint")
    id("com.arcx.gradle.check.spotless")
    id("com.arcx.gradle.check.spotless-java")
    id("com.arcx.gradle.check.spotless-kotlin")
    id("com.arcx.gradle.feature.git-properties-file")
    id("com.arcx.gradle.feature.java-compile")
    id("com.arcx.gradle.feature.java-doc")
    id("com.arcx.gradle.feature.java-execute")
    id("com.arcx.gradle.feature.test")
    id("com.arcx.gradle.report.test-logger")
}

// Make the Jar itself executable by setting the 'Main-Class' manifest attribute.
tasks.jar { manifest { attributes("Main-Class" to application.mainClass) } }

tasks.check { dependsOn(tasks.jacocoTestReport) }

// The 'application' plugin activates the following tasks as part of 'assemble'.
// As we do not use these results right now, disable them:
tasks.startScripts { enabled = false }

tasks.distTar { enabled = false }

tasks.distZip { enabled = false }
