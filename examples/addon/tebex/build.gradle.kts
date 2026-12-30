plugins {
    `java-plugin`
}

project.group = "${rootProject.group}.tebex"
project.version = "1.0.0"

dependencies {
    compileOnlyApi(project(":"))
}

tasks {
    jar {
        destinationDirectory.set(rootDir.resolve("run").resolve("paper").resolve("plugins").resolve("Tinker").resolve("extensions"))
    }
}