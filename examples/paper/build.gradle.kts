plugins {
    id("xyz.jpenilla.run-paper")

    `shadow-plugin`
    `paper-plugin`
}

project.group = "${rootProject.group}.paper"

dependencies {
    compileOnly(project(":"))
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.papermc.get().replace(".build.+", ""))

        runDirectory(rootDir.resolve("run").resolve("paper"))
    }
}