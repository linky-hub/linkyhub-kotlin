plugins {
    kotlin("jvm") version "2.1.21"
    id("com.vanniktech.maven.publish") version "0.34.0"
}

group = "net.linkyhub"
version = providers.gradleProperty("version").getOrElse("0.1.0")

repositories { mavenCentral() }

kotlin { jvmToolchain(17) }

dependencies {
    implementation("com.squareup.moshi:moshi-kotlin:1.15.2")
    implementation("com.squareup.moshi:moshi-adapters:1.15.2")
    api("com.squareup.okhttp3:okhttp:5.1.0")
    implementation(kotlin("reflect"))
    testImplementation(kotlin("test"))
}

tasks.test { useJUnitPlatform() }

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)
    signAllPublications()
    coordinates("net.linkyhub", "linkyhub-kotlin", version.toString())
    pom {
        name.set("Linky Hub Kotlin SDK")
        description.set("Official Linky Hub SDK for Kotlin.")
        url.set("https://github.com/linky-hub/linkyhub-kotlin")
        licenses { license { name.set("MIT"); url.set("https://opensource.org/licenses/MIT") } }
        developers { developer { name.set("Linky Hub"); url.set("https://linkyhub.net") } }
        scm {
            url.set("https://github.com/linky-hub/linkyhub-kotlin")
            connection.set("scm:git:https://github.com/linky-hub/linkyhub-kotlin.git")
        }
    }
}
