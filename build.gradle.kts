plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.jetbrains.compose.plugin)
    `maven-publish`
}

group = "org.connecttag.libs.kotlin"
version = "1.0.0"

android {
    namespace = "org.connecttag.features.permissions.ui"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui.tooling.preview)
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "org.connecttag.libs.kotlin"
                artifactId = "permissions-ui-compose"
                version = "1.0.0"

                pom {
                    name.set("ConnectTag Permissions UI Compose")
                    description.set("Modern Jetpack Compose UI components for requesting, managing, and presenting Android runtime permissions")
                    url.set("https://github.com/connecttag/permissions-ui-compose")
                    licenses {
                        license {
                            name.set("The Apache License, Version 2.0")
                            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }
                    developers {
                        developer {
                            id.set("connecttagye")
                            name.set("Connect Tag")
                            email.set("connecttagye@gmail.com")
                        }
                    }
                    scm {
                        connection.set("scm:git:https://github.com/connecttag/permissions-ui-compose.git")
                        developerConnection.set("scm:git:ssh://git@github.com:connecttag/permissions-ui-compose.git")
                        url.set("https://github.com/connecttag/permissions-ui-compose/tree/main")
                    }
                }
            }
        }
    }
}
