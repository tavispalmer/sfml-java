plugins {
    id("cpp-library")
}

tasks.withType(CppCompile::class.java).configureEach {
    includes("/opt/homebrew/opt/openjdk/include")
}
