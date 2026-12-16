plugins {
    kotlin("jvm") version "2.5.0" apply false
}

allprojects {
    group = "dev.itayp.nescioquid"
    version = rootProject.version // sourced from gradle.properties; the release workflow reads it too

    repositories {
        mavenCentral()
    }
}
