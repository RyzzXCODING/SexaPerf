plugins {
    id("fabric-loom") version "1.6.2"
}

description = "SexaPerf - Minecraft client-side performance and rendering optimization mod"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://maven.fabricmc.net") }
}

dependencies {
    minecraft("com.mojang:minecraft:1.21.11")
    mappings("net.fabricmc:yarn:1.21.11+build.1")
    modImplementation("net.fabricmc:fabric-loader:0.16.14")
}

// Only SexaPerf classes + resources are bundled. No Iris, no Sodium, no Mod Menu,
// no Cloth Config, no other mods. Compile-time shims are excluded from the JAR.
tasks.named<Jar>("jar") {
    manifest {
        attributes("Implementation-Title" to "SexaPerf",
            "Implementation-Version" to project.property("mod_version").toString())
    }
    // Exclude compile-time shims from the shipped JAR.
    exclude("net/fabricmc/api/**")
    exclude("com/terraformersmc/modmenu/**")
    exclude("sexaperf/config/shim/**")
}
