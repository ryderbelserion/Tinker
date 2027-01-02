plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Tinker"

listOf(
    "examples/addon/weeb-addon" to "weeb-addon",
    "examples/addon/tebex" to "tebex-addon",

    "examples/velocity" to "velocity",
    "examples/paper" to "paper",
).forEach {
    includeProject(it.first, it.second)
}

fun includeProject(folder: String, name: String) {
    includeProject(name) {
        this.name = "${rootProject.name.lowercase()}-$name"
        this.projectDir = file(folder)
    }
}

fun includeProject(name: String, block: ProjectDescriptor.() -> Unit) {
    include(name)
    project(":$name").apply(block)
}