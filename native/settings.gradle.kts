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

rootProject.name = "native"
include(":core")
include(":ui:kana")
include(":ui:dictionary")
include(":android:dictionary")
include(":desktop:dictionary")
include(":android:japanese-dictionary")
include(":desktop:japanese-dictionary")
include(":android:multilingual-dictionary")
include(":desktop:multilingual-dictionary")
