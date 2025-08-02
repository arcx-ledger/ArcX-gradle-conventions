
plugins {
    id("java-library")
    id("com.arcx.gradle.feature.publish-maven-repository")
    id("com.arcx.gradle.feature.publish-gradle-plugin-portal")
    id("jacoco")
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

tasks.check { dependsOn(tasks.jacocoTestReport) }

extraJavaModuleInfo {
    failOnMissingModuleInfo = false
    failOnAutomaticModules = false
}
