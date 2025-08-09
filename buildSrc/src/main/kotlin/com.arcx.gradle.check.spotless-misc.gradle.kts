
import com.arcx.gradle.spotless.LicenseHeader

plugins { id("com.diffplug.spotless") }

spotless {
    format("misc") {
        target("**/*.properties")

        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()

        licenseHeader(LicenseHeader.yamlFormat(project), "$").updateYearWithLatest(true)
    }
}
