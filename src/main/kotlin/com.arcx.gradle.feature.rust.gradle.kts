
import com.arcx.gradle.extensions.CargoExtension
import com.arcx.gradle.extensions.CargoToolchain

plugins { id("java") }

val cargo = project.extensions.create<CargoExtension>("cargo")

cargo.targets(*CargoToolchain.values())
