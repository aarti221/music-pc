plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.compose.desktop") version "1.13.0"
}

group = "app.aether"
version = "3.1.1"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":ytmusic"))
    implementation(project(":core:model"))
    implementation(project(":core:lyrics"))
    implementation(project(":core:transfer"))
    implementation(project(":core:automix"))
    implementation(project(":sources:youtube"))
    implementation(project(":sources:local"))
    implementation(project(":sources:addon"))
    implementation(project(":sources:apple"))
    implementation(project(":sources:canvas"))

    implementation(composeBom())

    implementation("org.jetbrains.skiko:skiko-runtime:0.158.0")
    implementation("org.jetbrains.skiko:skiko-runtime-linux-arm64:0.158.0")
    implementation("org.jetbrains.skiko:skiko-runtime-linux-x64:0.158.0")

    implementation("org.jetbrains.compose:compose-ui")
    implementation("org.jetbrains.compose:compose-ui-graphics")
    implementation("org.jetbrains.compose:compose-ui-text")
    implementation("org.jetbrains.compose:compose-ui-tooling")
    implementation("org.jetbrains.compose:compose-ui-tooling-preview")
}

compose {
    platform = platform("org.jetbrains.compose:compose-bom:1.13.0")

    set("skiko", "linux-arm64", "0.158.0")
    set("skiko", "linux-x64", "0.158.0")
}