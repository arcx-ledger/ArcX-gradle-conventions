
plugins {
    id("java")
    id("maven-publish")
    id("signing")
    id("io.freefair.maven-central.validate-poms")
    id("com.arcx.gradle.base.lifecycle")
}

java {
    withJavadocJar()
    withSourcesJar()
}

val publishSigningEnabled =
    providers.gradleProperty("publishSigningEnabled").getOrElse("false").toBoolean()

tasks.withType<Sign>().configureEach { enabled = publishSigningEnabled }

signing {
    sign(publishing.publications)
    useGpgCmd()
}

publishing.publications.withType<MavenPublication>().configureEach {
    versionMapping {
        // Everything published takes the versions from the resolution result.
        // These are the versions we define in 'arcx-dependency-versions'
        // and use consistently in all modules.
        allVariants { fromResolutionResult() }
    }

    suppressAllPomMetadataWarnings()

    pom {
        name = project.name
        url = "https://github.com/arcx-ledger/"
        inceptionYear = "2025"

        description =
            providers
                .fileContents(layout.projectDirectory.file("../description.txt"))
                .asText
                .orElse(provider(project::getDescription))
                .map { it.replace("\n", " ").trim() }
                .orElse("")

        organization {
            name = "ArcX - a Linux Foundation Decentralized Trust project"
            url = "https://github.com/arcx-ledger/"
        }

        @Suppress("UnstableApiUsage") val repoName = rootProject.name

        issueManagement {
            system = "GitHub"
            url = "https://github.com/arcx-ledger/$repoName/issues"
        }

        licenses {
            license {
                name = "Apache License, Version 2.0"
                url = "https://raw.githubusercontent.com/arcx-ledger/$repoName/main/LICENSE"
            }
        }

        scm {
            connection = "scm:git:git://github.com/arcx-ledger/$repoName.git"
            developerConnection = "scm:git:ssh://github.com:arcx-ledger/$repoName.git"
            url = "https://github.com/arcx-ledger/$repoName"
        }

        developers {
            developer {
                id = "arcx"
                name = "The ArcX Team"
                email = "info@lfdecentralizedtrust.org"
                organization = "ArcX - a Linux Foundation Decentralized Trust project"
                organizationUrl = "https://github.com/arcx-ledger/ArcX-gradle-conventions"
            }
        }
    }
}

tasks.named("qualityCheck") { dependsOn(tasks.validatePomFiles) }

tasks.named("qualityGate") { dependsOn(tasks.validatePomFiles) }
