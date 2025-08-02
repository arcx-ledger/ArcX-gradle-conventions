
import com.arcx.gradle.spotless.LicenseHeader

plugins { id("com.diffplug.spotless") }

spotless {
    kotlinGradle {
        ktfmt().kotlinlangStyle()

        licenseHeader(
                LicenseHeader.javaFormat(project),
                "(import|plugins|pluginManagement|dependencyResolutionManagement|repositories|tasks|allprojects|subprojects|buildCache|version)"
            )
            .updateYearWithLatest(true)
    }
}
