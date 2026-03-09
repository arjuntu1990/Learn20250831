pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Learn20250831"
include(":app")
include(":feature")
include(":feature:books")
include(":feature:translations")
include(":core")
include(":core:ui")
include(":core:data")
include(":core:model")
include(":core:domain")
include(":core:network")
include(":feature:chapters")
