plugins {
    `shadow-plugin`
}

project.group = "${rootProject.group}.weebs"
project.version = "1.0.0"

dependencies {
    compileOnlyApi(project(":tinker-common"))
}

tasks {
    shadowJar {
        destinationDirectory.set(rootDir.resolve("run").resolve("velocity").resolve("plugins").resolve("fusion").resolve("extensions"))
    }
}