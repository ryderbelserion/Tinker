pluginManagement {
    repositories {
        gradlePluginPortal()
    }
}

rootProject.name = "Tinker"

listOf(
    "examples/addon/weeb-addon" to "weeb-addon",

    "examples/paper" to "paper",
    "examples/velocity" to "velocity",

    "common" to "common"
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