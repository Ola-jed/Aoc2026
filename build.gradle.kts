
plugins {
    kotlin("jvm") version "2.4.21"
    application
}

group = "com.ola"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(23)
}

application {
    mainClass.set("MainKt")
}

tasks.test {
    useJUnitPlatform()
}
