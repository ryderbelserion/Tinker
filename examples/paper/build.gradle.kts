plugins {
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    api(project(":tinker-common"))
}