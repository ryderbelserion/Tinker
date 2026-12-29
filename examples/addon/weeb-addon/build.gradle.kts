plugins {
    `java-plugin`
}

project.group = "${rootProject.group}.weebs"
project.version = "1.0.0"

dependencies {
    compileOnlyApi(project(":"))
}

tasks {
    jar {
        destinationDirectory.set(rootDir.resolve("run").resolve("velocity").resolve("plugins").resolve("tinker").resolve("extensions"))
    }
}