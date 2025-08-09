
version =
    providers
        .fileContents(rootProject.layout.projectDirectory.file("version.txt"))
        .asText
        .orElse(
            provider {
                if (project.parent == null) {
                    ""
                } else {
                    throw RuntimeException("version.txt file not found")
                }
            }
        )
        .get()
        .trim()
