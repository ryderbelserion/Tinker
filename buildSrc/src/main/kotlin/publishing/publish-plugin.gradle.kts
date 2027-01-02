plugins {
    id("java-plugin")

    `maven-publish`
    signing
}

val author = rootProject.property("repository_owner").toString()
val projectName = rootProject.name

val env: Map<String, String> = System.getenv()

java {
    withSourcesJar()
    withJavadocJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])

            groupId = rootProject.group.toString()
            artifactId = projectName.lowercase()
            version = rootProject.version.toString()

            pom {
                name.set(projectName)
                description.set(rootProject.description)
                inceptionYear.set("2026")

                url.set("https://github.com/$author/$projectName/")

                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }

                developers {
                    developer {
                        id.set(author)
                        name.set("Ryder Belserion")
                        url.set("https://github.com/$author/")
                    }
                }

                scm {
                    url.set("https://github.com/$author/$projectName/")
                    connection.set("scm:git:https://github.com/$author/$projectName.git")
                    developerConnection.set("scm:git:ssh://git@github.com/$author/$projectName.git")
                }
            }
        }
    }

    repositories {
        maven {
            url = uri("https://repo.crazycrew.us/releases")
            name = projectName

            credentials {
                username = env.getOrDefault("GRADLE_USERNAME", "")
                password = env.getOrDefault("GRADLE_PASSWORD", "")
            }
        }
    }
}

signing {
    val signingPassword = env.getOrDefault("SIGNING_PASSWORD", "")
    val signingKey = env.getOrDefault("SIGNING_KEY", "")

    isRequired = signingKey.isNotBlank()

    if (signingKey.isNotBlank()) {
        useInMemoryPgpKeys(signingKey, signingPassword)

        sign(publishing.publications["maven"])
    }
}