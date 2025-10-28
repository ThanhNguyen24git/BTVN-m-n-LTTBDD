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

    // BỔ SUNG KHAI BÁO ID VÀ PHIÊN BẢN CỦA PLUGIN
    plugins {
        // Khai báo plugin Google Services
        // Sử dụng phiên bản 4.4.0 hoặc kiểm tra phiên bản mới nhất trên trang Firebase
        id("com.google.gms.google-services") version "4.4.0"
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "BTVN004"
include(":app")
