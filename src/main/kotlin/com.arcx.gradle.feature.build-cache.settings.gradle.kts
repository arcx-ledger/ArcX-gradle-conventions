
import com.arcx.gradle.environment.EnvAccess

buildCache {
    remote<HttpBuildCache> {
        url = uri("https://cache.gradle.arcx.svcs.eng.arcxlabs.io/cache/")

        isUseExpectContinue = true
        isEnabled = !gradle.startParameter.isOffline

        val ci = EnvAccess.isCiServer(providers)
        val gradleCacheUsername = providers.environmentVariable("GRADLE_CACHE_USERNAME")
        val gradleCachePassword = providers.environmentVariable("GRADLE_CACHE_PASSWORD")
        if (ci && gradleCacheUsername.isPresent && gradleCachePassword.isPresent) {
            isPush = true
            credentials {
                username = gradleCacheUsername.get()
                password = gradleCachePassword.get()
            }
        }
    }
}
