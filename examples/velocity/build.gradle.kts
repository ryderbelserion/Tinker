plugins {
    id("xyz.jpenilla.run-velocity")

    `velocity-plugin`
    `shadow-plugin`
}

project.group = "${rootProject.group}.velocity"

dependencies {
    api(project(":"))
}

tasks {
    runVelocity {
        velocityVersion(libs.versions.velocity.get())

        runDirectory(rootDir.resolve("run").resolve("velocity"))
    }
}