
plugins { id("maven-publish") }

if (gradle.startParameter.taskNames.any { it.startsWith("release") }) {
    // We apply the 'artifactregistry' plugin conditionally, as there is the following issue:
    // - It does not support configuration cache.
    apply(plugin = "com.google.cloud.artifactregistry.gradle-plugin")
}

publishing.repositories {
    maven("artifactregistry://us-maven.pkg.dev/arcx-registry/maven-prerelease-channel") {
        name = "prereleaseChannel"
    }
    maven("artifactregistry://us-maven.pkg.dev/arcx-registry/maven-develop-snapshots") {
        name = "developSnapshot"
    }
    maven("artifactregistry://us-maven.pkg.dev/arcx-registry/maven-develop-daily-snapshots") {
        name = "developDailySnapshot"
    }
    maven("artifactregistry://us-maven.pkg.dev/arcx-registry/maven-develop-commits") {
        name = "developCommit"
    }
    maven("artifactregistry://us-maven.pkg.dev/arcx-registry/maven-adhoc-commits") {
        name = "adhocCommit"
    }
}

// Register one 'release*' task for each publishing repository
publishing.repositories.all {
    val ucName = name.replaceFirstChar { it.titlecase() }
    tasks.register("release$ucName") {
        group = "release"
        dependsOn(tasks.named("publishMavenPublicationTo${ucName}Repository"))
    }
}
