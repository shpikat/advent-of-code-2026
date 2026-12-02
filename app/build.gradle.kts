plugins {
    alias(libs.plugins.kotlin.jvm)
    application
    id("idea")
}

kotlin {
    jvmToolchain(libs.versions.jdk.get().toInt())
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    useJUnitPlatform()
}

idea {
    module {
        isDownloadJavadoc = true
        isDownloadSources = true
    }
}
