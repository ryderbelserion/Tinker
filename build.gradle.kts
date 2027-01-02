import utils.convertList

plugins {
    `publish-plugin`
}

dependencies {
    api(libs.scribe.api)
    api(libs.jspecify)
}

val header = listOf(
    "/*",
    "* Copyright (c) 2026 Ryder Belserion",
    "* SPDX-License-Identifier: MIT",
    "*/"
).convertList()

tasks {
    register("headers") {
        group = rootProject.name.lowercase()
        description = "Appends a license header to each class!"

        rootProject.fileTree("src") {
            include("**/*.java")
        }.forEach { file ->
            val content = file.readText()

            if (!content.contains("SPDX-License-Identifier:")) {
                file.writeText(header + content)
            }
        }
    }
}