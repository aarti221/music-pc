pluginManagement {
    repositories {
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "aether"

include(":desktop")

include(":ytmusic")
include(":core:model")
include(":core:lyrics")
include(":core:transfer")
include(":core:automix")
include(":sources:youtube")
include(":sources:local")
include(":sources:addon")
include(":sources:apple")
include(":sources:canvas")