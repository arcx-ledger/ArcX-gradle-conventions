
plugins { id("com.diffplug.spotless") }

spotless {
    flexmark {
        target("**/*.md")
        targetExclude("platform-sdk/sdk/**", "node_modules/**")
        flexmark()
        trimTrailingWhitespace()
        leadingTabsToSpaces()
        endWithNewline()
    }
}
