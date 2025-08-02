
plugins {
    id("java")
    id("antlr")
    id("com.arcx.gradle.base.jpms-modules")
}

configurations {
    // Treat the ANTLR compiler as a separate tool that should not end up on the compile/runtime
    // classpath of our runtime.
    api { setExtendsFrom(extendsFrom.filterNot { it == antlr.get() }) }
    // Get ANTLR version from 'arcx-dependency-versions'
    antlr { extendsFrom(configurations["internal"]) }
}

dependencies { antlr("org.antlr:antlr4") }


java { withSourcesJar() }

tasks.named("sourcesJar") { dependsOn(tasks.generateGrammarSource) }

tasks.withType<com.autonomousapps.tasks.CodeSourceExploderTask>().configureEach {
    dependsOn(tasks.withType<AntlrTask>())
}

tasks.withType<com.diffplug.gradle.spotless.SpotlessTask>().configureEach {
    dependsOn(tasks.withType<AntlrTask>())
}
