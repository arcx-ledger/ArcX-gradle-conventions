
package com.arcx.gradle.test

import org.assertj.core.api.Assertions.assertThat
import org.gradle.testkit.runner.TaskOutcome
import com.arcx.gradle.test.fixtures.GradleProject
import org.junit.jupiter.api.Test

class BenchmarkTest {

    @Test
    fun `can use jmhJar task`() {
        val p = GradleProject().withMinimalStructure()
        p.moduleBuildFile(
            """
            plugins { id("com.arcx.gradle.feature.benchmark") }
            """
                .trimIndent()
        )

        val result = p.run("jmhJar")

        assertThat(result.task(":module-a:jmhJar")?.outcome).isEqualTo(TaskOutcome.SUCCESS)
    }
}
