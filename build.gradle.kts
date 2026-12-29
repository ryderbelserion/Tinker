plugins {
    id("com.gradleup.shadow") version "9.6.1"

    id("xyz.jpenilla.run-velocity")
    id("xyz.jpenilla.run-paper")

    `publish-plugin`
}

dependencies {
    implementation(libs.scribe.api)
    implementation(libs.jspecify)
}

tasks {
    shadowJar {
        duplicatesStrategy = DuplicatesStrategy.EXCLUDE

        val plugins = subprojects.map { project -> project.tasks.jar }

        dependsOn(plugins)

        plugins.forEach { plugin ->
            from(zipTree(plugin.flatMap { project -> project.archiveFile }))
        }

        archiveClassifier.set("")
    }

    jar {
        enabled = false
    }

    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())

        pluginJars.setFrom(rootProject.tasks.jar)

        runDirectory(rootDir.resolve("run").resolve("paper"))
    }

    runVelocity {
        velocityVersion(libs.versions.velocity.get())

        pluginJars.setFrom(rootProject.tasks.jar)

        runDirectory(rootDir.resolve("run").resolve("velocity"))
    }
}