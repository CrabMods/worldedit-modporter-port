import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

plugins {
    id("net.neoforged.moddev")
    `java-library`
}

applyPlatformAndCoreConfiguration(javaRelease = 25)
applyShadowConfiguration()

val minecraftVersion = "26.1.2"
val nextMajorMinecraftVersion: String = minecraftVersion.split('.').let { (useless, major) ->
    "$useless.${major.toInt() + 1}"
}
val forgeVersion = "26.1.2.126"

dependencies {
    "api"(project(":worldedit-core"))
    "implementation"(platform("org.apache.logging.log4j:log4j-bom:${Versions.LOG4J}") {
        because("Mojang provides Log4J")
    })

}

neoForge {
    version = "26.1.2.126"

    accessTransformers.from(file("src/main/resources/META-INF/accesstransformer.cfg"))

    runs {
        register("client") {
            client()
        }
        register("server") {
            server()
            programArgument("--nogui")
        }
        register("gameTestServer") {
            type = "gameTestServer"
            systemProperty("neoforge.enabledGameTestNamespaces", "worldedit")
        }
    }

    mods {
        register("worldedit") {
            sourceSet(sourceSets["main"])
        }
    }
}

configure<JavaPluginExtension> {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

configurations.named("additionalRuntimeClasspath") {
    extendsFrom(configurations.api.get())
}

configure<BasePluginExtension> {
    archivesName.set("${archivesName.get()}-mc$minecraftVersion")
}

val javaComponent = components["java"] as AdhocComponentWithVariants

tasks.register<Jar>("deobfJar") {
    from(sourceSets["main"].output)
    archiveClassifier.set("dev")
}

configure<PublishingExtension> {
    publications.named<MavenPublication>("maven") {
        artifactId = the<BasePluginExtension>().archivesName.get()
        from(components["java"])
    }
}

tasks.named<Copy>("processResources") {
    // this will ensure that this task is redone when the versions change.
    val properties = mapOf(
        "version" to project.ext["internalVersion"],
        "forgeVersion" to forgeVersion,
        "minecraftVersion" to minecraftVersion,
        "nextMajorMinecraftVersion" to nextMajorMinecraftVersion
    )
    properties.forEach { (key, value) ->
        inputs.property(key, value)
    }

    filesMatching("META-INF/neoforge.mods.toml") {
        expand(properties)
    }

    // copy from -core resources as well
    from(project(":worldedit-core").tasks.named("processResources"))
}

addJarManifest(WorldEditKind.Mod, includeClasspath = false)

tasks.named<ShadowJar>("shadowJar") {
    dependencies {
        relocate("org.antlr.v4", "com.sk89q.worldedit.antlr4")

        include(dependency("org.antlr:antlr4-runtime"))
        include(dependency("org.mozilla:rhino-runtime"))
    }
    minimize {
        exclude(dependency("org.mozilla:rhino-runtime"))
    }
}

// modporter-neo2612-packaging-v1
plugins.withId("java") {
    extensions.getByType(org.gradle.api.tasks.SourceSetContainer::class.java).named("main") {
        resources.exclude(".cache", ".cache/**")
    }
    tasks.withType(org.gradle.api.tasks.bundling.AbstractArchiveTask::class.java).configureEach {
        isPreserveFileTimestamps = false
        isReproducibleFileOrder = true
    }
    tasks.withType(org.gradle.api.tasks.bundling.Jar::class.java).configureEach {
        exclude(".cache", ".cache/**")
        from("MODPORTER-LICENSES") { into("META-INF/modporter") }
    }
}
