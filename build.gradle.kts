plugins {
    id("jacoco")
}

group = "com.github.iamlukovkin.tradebusinessgis"
version = "2026.05.17"

subprojects {
    repositories {
        mavenCentral()
        mavenLocal()
    }

    plugins.withType<JavaPlugin> {
        apply(plugin= "jacoco")

        dependencies {
            "testImplementation"(libs.junit.jupiter.api)
            "testImplementation"(libs.mockito.junit.jupiter)
            "testImplementation"(libs.mockito.core)
            "testRuntimeOnly"(libs.junit.jupiter.engine)
            "testRuntimeOnly"(libs.junit.jupiter.platform.launcher)
            "compileOnly"(libs.org.projectlombok.lombok)
            "annotationProcessor"(libs.org.projectlombok.lombok)
            "testCompileOnly"(libs.org.projectlombok.lombok)
            "testAnnotationProcessor"(libs.org.projectlombok.lombok)
        }

        extensions.getByType<org.gradle.api.plugins.JavaPluginExtension>().apply {
            toolchain.languageVersion.set(JavaLanguageVersion.of(21))
        }

        tasks.named<Test>("test") {
            useJUnitPlatform()
            testLogging {
                events("passed", "skipped", "failed")
                exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
            }
        }
    }
}
