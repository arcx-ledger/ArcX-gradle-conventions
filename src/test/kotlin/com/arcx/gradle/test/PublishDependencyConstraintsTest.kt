
package com.arcx.gradle.test

import org.assertj.core.api.Assertions.assertThat
import com.arcx.gradle.test.fixtures.GradleProject
import org.junit.jupiter.api.Test

class PublishDependencyConstraintsTest {

    @Test
    fun `can publish constraints from platform`() {
        val p = GradleProject().withMinimalStructure()
        p.dependencyVersionsFile(
            """
            plugins {
                id("com.arcx.gradle.base.lifecycle")
                id("com.arcx.gradle.base.jpms-modules")
            }
            dependencies.constraints {
                api("io.grpc:grpc-netty:1.69.0")
            }"""
                .trimIndent()
        )
        p.moduleBuildFile(
            """
            plugins { 
                id("com.arcx.gradle.module.library")
                id("com.arcx.gradle.feature.publish-dependency-constraints")
            }
            dependencies {
                publishDependencyConstraint("io.grpc:grpc-netty")
            }
          """
                .trimIndent()
        )

        p.run("generateMetadataFileForMavenPublication")

        assertThat(p.file("product/module-a/build/publications/maven/module.json"))
            .content()
            .contains(
                """
            |      "dependencyConstraints": [
            |        {
            |          "group": "io.grpc",
            |          "module": "grpc-netty",
            |          "version": {
            |            "requires": "1.69.0"
            |          }
            |        }
            |      ],"""
                    .trimMargin()
            )
    }
}
