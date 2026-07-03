plugins {
    kotlin("jvm") version "1.9.23"
    application
}

group = "com.notelogger"
version = "1.0"

repositories {
    mavenCentral()
}

application {
    mainClass.set("MainKt")
}
