import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

dependencies {
    compileOnly(libs.paper)
    annotationProcessor(libs.paper)
    compileOnly("com.github.MilkBowl:VaultAPI:1.7")

    implementation(platform("com.intellectualsites.bom:bom-newest:1.35"))
    compileOnly("com.intellectualsites.plotsquared:plotsquared-core")
    compileOnly("com.intellectualsites.plotsquared:plotsquared-bukkit") { isTransitive = false }
    compileOnly("dev.triumphteam:triumph-gui:3.1.7")
    compileOnly("com.fastasyncworldedit:FastAsyncWorldEdit-Core")
    compileOnly("de.kuchengames.dependencies:KuchenDependencies-Bukkit:1.0-SNAPSHOT")
    compileOnly("io.netty:netty-all:5.0.0.Alpha2")
    compileOnly("com.fastasyncworldedit:FastAsyncWorldEdit-Bukkit") { isTransitive = false }
}

tasks.named<ShadowJar>("shadowJar") {
    this.archiveClassifier.set(null as String?)
    this.archiveFileName.set("${project.name}-${project.version}.${this.archiveExtension.getOrElse("jar")}")
    this.destinationDirectory.set(file("$projectDir/../out"))
    // Get rid of all the libs which are 100% unused.
    minimize()
    mergeServiceFiles()
}

