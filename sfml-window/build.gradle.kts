plugins {
    id("java")
}

tasks.withType(Jar::class.java).configureEach {
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    from(project(":sfml-window-native").tasks.named("linkDebug"))
}
