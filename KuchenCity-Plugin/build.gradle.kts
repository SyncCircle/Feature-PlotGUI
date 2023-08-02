import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar

dependencies {
    compileOnly(libs.paper)
    annotationProcessor(libs.paper)
    compileOnly("com.github.MilkBowl:VaultAPI:1.7")

}

tasks.named<ShadowJar>("shadowJar") {
    this.archiveClassifier.set(null as String?)
    this.archiveFileName.set("${project.name}-${project.version}.${this.archiveExtension.getOrElse("jar")}")
    this.destinationDirectory.set(file("$projectDir/../out"))
    // Get rid of all the libs which are 100% unused.
    minimize()
    mergeServiceFiles()
}