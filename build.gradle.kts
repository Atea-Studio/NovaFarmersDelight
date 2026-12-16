group = "fr.ateastudio.farmersdelight"
// Version = tag de la release GitHub (v1.6.0 -> 1.6.0), via -PversionOverride=1.6.0
// En local, sans -PversionOverride, on retombe sur la version de dev ci-dessous.
version = (project.findProperty("versionOverride") as String?)
    ?.removePrefix("v")
    ?.takeIf { it.matches(Regex("""\d+\.\d+\.\d+.*""")) }
    ?: "1.5.1"

plugins {
    alias(libs.plugins.kotlin)
    alias(libs.plugins.nova)
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.xenondevs.xyz/releases")
}

dependencies {
    implementation(libs.nova)
    testImplementation(kotlin("test"))
}

addon {
    name = "FarmersDelight"
    version = project.version.toString()
    main = "fr.ateastudio.farmersdelight.NovaFarmersDelight"
    authors = listOf("Katalijst")
    description = "Farming's Delight ported to Nova"
    website = "https://atea-studio.fr/nova-addons"
    prefix = "FarmersDelight"
    
    // output directory for the generated addon jar is read from the "outDir" project property (-PoutDir="...")
    val outDir = project.findProperty("outDir")
    if (outDir is String)
        destination.set(File(outDir))
}
