import com.vanniktech.maven.publish.Checksum

plugins {
    id("com.vanniktech.maven.publish")
    id("java-plugin")
}

val author = rootProject.property("repository_owner").toString()
val projectName = rootProject.name

mavenPublishing {
    checksums(Checksum.MD5, Checksum.SHA1, Checksum.SHA256, Checksum.SHA512)
    excludeSignatureChecksums(false)

    publishToMavenCentral(automaticRelease = true)
    signAllPublications()

    coordinates(rootProject.group.toString(), projectName.lowercase(), rootProject.version.toString())

    pom {
        name.set(projectName)

        description.set(rootProject.description)

        inceptionYear.set("2026")

        url.set("https://github.com/${author}/${projectName}/")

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
                url.set("https://github.com/${author}/")
            }
        }

        scm {
            url.set("https://github.com/${author}/${projectName}/")
            connection.set("scm:git:git://github.com/${author}/${projectName}.git")
            developerConnection.set("scm:git:ssh://git@github.com/ryderbelserion/${projectName}.git")
        }
    }
}

publishing {
    repositories {
        maven {
            url = uri("https://repo.crazycrew.us/releases")
            name = projectName

            credentials {
                username = System.getenv().getOrDefault("GRADLE_USERNAME", "")
                password = System.getenv().getOrDefault("GRADLE_PASSWORD", "")
            }
        }
    }
}