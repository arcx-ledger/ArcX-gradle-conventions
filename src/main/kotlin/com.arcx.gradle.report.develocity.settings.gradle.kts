
import com.arcx.gradle.environment.EnvAccess

plugins { id("com.gradle.develocity") }

develocity {
    buildScan {
        val publishBuildScan = EnvAccess.isCiServer(providers)
        termsOfUseUrl = "https://gradle.com/help/legal-terms-of-use"
        termsOfUseAgree = "yes"
        // Enable Gradle Build Scan only with explicit '-Pscan'
        publishing.onlyIf { publishBuildScan }
    }
}
