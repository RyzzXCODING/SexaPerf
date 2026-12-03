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
    maven { url = uri("https://modmaven.modrinth.com/") }
}

dependencies {
    minecraft("com.mojang:minecraft:1.21.11")
    mappings("net.fabricmc:yarn:1.21.11+build.1")
    modImplementation("net.fabricmc:fabric-loader:0.16.14")
}

// Only SexaPerf classes + resources are bundled. No Iris, no Sodium, no other mods.
// The compile-time shim in net/fabricmc/api is excluded below so it does not
// conflict with the real fabric-api classes at runtime.
tasks.named<Jar>("jar") {
    manifest {
        attributes("Implementation-Title" to "SexaPerf",
            "Implementation-Version" to project.property("mod_version").toString())
    }
    // The default jar already bundles sourceSets.main.output. Exclude the compile-time
    // fabric-api shim so it does not conflict with real fabric-api classes at runtime.
    exclude("net/fabricmc/api/**")
}
