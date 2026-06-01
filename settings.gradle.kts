pluginManagement {
    repositories {
        google()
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

rootProject.name = "MoneyFlow"

include(":app")
include(":domain")
include(":data")
include(":core:core-database")
include(":core:core-ui")
include(":core:core-common")
include(":feature:feature-dashboard")
include(":feature:feature-transactions")
include(":feature:feature-goals")
include(":feature:feature-reports")
include(":feature:feature-profile")