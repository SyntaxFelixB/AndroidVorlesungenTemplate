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

rootProject.name = "AndroidVorlesung"
include(":woche3UIStates")
include(":woche1kotlin")
include(":woche2jetpackcompose")
include(":woche4navigation")
include(":woche5projektwoche")
include(":woche6api")
include(":woche7datenbanken")
include(":woche8projektwoche2")
include(":woche9architektur")
include(":woche10weiterekomponenten")
