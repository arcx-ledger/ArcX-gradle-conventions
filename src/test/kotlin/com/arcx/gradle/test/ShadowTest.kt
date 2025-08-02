
package com.arcx.gradle.test

import org.assertj.core.api.Assertions.assertThat
import org.gradle.testkit.runner.TaskOutcome
import com.arcx.gradle.test.fixtures.GradleProject
import org.junit.jupiter.api.Test

class ShadowTest {

    @Test
    fun `can build a fatjar for an application`() {
        val p = GradleProject().withMinimalStructure()
        p.dependencyVersionsFile(
            """
            plugins {
                id("com.arcx.gradle.base.lifecycle")
                id("com.arcx.gradle.base.jpms-modules")
            }
            dependencies.constraints {
                api("org.apache.commons:commons-lang3:3.14.0") { because("org.apache.commons.lang3") }
            }
            """
                .trimIndent()
        )
        p.moduleInfoFile(
            """
            module com.arcx.product.module.a {
                requires org.apache.commons.lang3;
            }"""
                .trimIndent()
        )
        p.moduleBuildFile(
            """
            plugins {
                id("com.arcx.gradle.module.application")
                id("com.arcx.gradle.feature.shadow")
            }
            application {
                mainClass = "com.arcx.product.module.a.ModuleA"
            }
        """
                .trimIndent()
        )

        val result = p.run("shadowJar")

        assertThat(result.task(":module-a:shadowJar")?.outcome).isEqualTo(TaskOutcome.SUCCESS)
    }

    @Test
    fun `shadowJar does not run as part of assemble when combined with application plugin`() {
        val p = GradleProject().withMinimalStructure()
        p.moduleBuildFile(
            """
            plugins {
                id("com.arcx.gradle.feature.shadow")
                id("application")
            }
            application {
                mainClass = "com.arcx.product.module.a.ModuleA"
            }
        """
                .trimIndent()
        )

        val result = p.run("assemble")

        assertThat(result.task(":module-a:shadowJar")).isNull()
    }
}
