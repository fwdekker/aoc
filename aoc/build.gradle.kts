plugins {
    id("challenges.common")
    application
}

dependencies {
    implementation(project(":std"))
    implementation("org.jgrapht:jgrapht-core:1.5.3")
    implementation("org.jgrapht:jgrapht-ext:1.5.3")
    implementation("tools.aqua:z3-turnkey:5.3.3")

    testImplementation(project(":std", "test"))
}

application {
    val run = project.findProperty("day") ?: return@application
    require(run is String)
    require('.' in run)

    val (year, day) = run.split('.')
    mainClass.set("com.fwdekker.aoc.y$year.Day${day}Kt")
}
