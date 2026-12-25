group = "app.morphe.patches.pixelcamera.gallery"

patches {
    about {
        name = "Pine1044 Patches"
        description = "Open Pixel Camera previews in Ente Photos and browse Apple Music artist albums in Android Auto."
        source = "https://github.com/Pine1044/morphe-patches"
        author = "Pine1044"
        contact = "na"
        website = "https://github.com/Pine1044/morphe-patches"
        license = "GPLv3"
    }
}

// Separate configuration so gson is available at runtime for the
// generatePatchesList task but never bundled into the patches file.
val patchListGeneratorClasspath = configurations.create("patchListGeneratorClasspath")

dependencies {
    compileOnly(libs.gson)
    // Must match Morphe Patcher's ARSCLib version so D8 does not see duplicate classes.
    compileOnly(libs.arsclib)
    patchListGeneratorClasspath(libs.gson)
}

tasks {
    val patchesFile = jar.flatMap { it.archiveFile }

    register<JavaExec>("generatePatchesList") {
        description = "Build patch with patch list"

        dependsOn(build)

        classpath = sourceSets["main"].runtimeClasspath + patchListGeneratorClasspath
        mainClass.set("util.PatchListGeneratorKt")
        argumentProviders.add(CommandLineArgumentProvider {
            listOf(patchesFile.get().asFile.absolutePath)
        })
    }

    named("publish") {
        dependsOn("generatePatchesList")
    }
}
