
import com.arcx.gradle.spotless.LicenseHeader
import com.arcx.gradle.spotless.RepairDashedCommentsFormatterStep
import com.arcx.gradle.spotless.SortModuleInfoRequiresStep

plugins { id("com.diffplug.spotless") }

spotless {
    java {
        targetExclude("build/generated/sources/**/*.java", "build/generated/source/**/*.java")

        // fix errors due to dashed comment blocks (eg: /*-, /*--, etc)
        addStep(RepairDashedCommentsFormatterStep.create())
        // enable toggle comment support
        toggleOffOn()
        // apply flavor of google-java-format
        palantirJavaFormat()

        licenseHeader(LicenseHeader.javaFormat(project), "(package|import)")
            .updateYearWithLatest(true)
    }
    format("javaInfoFiles") {
        target("src/**/module-info.java", "src/**/package-info.java")

        // sort the 'requires' entries in 'module-info' files
        addStep(SortModuleInfoRequiresStep.create())

        licenseHeader(LicenseHeader.javaFormat(project), "(package|import|module|open|@|/\\*\\*)")
            .updateYearWithLatest(true)
    }
}

tasks.named("spotlessJavaInfoFiles") { dependsOn(tasks.named("spotlessJava")) }
