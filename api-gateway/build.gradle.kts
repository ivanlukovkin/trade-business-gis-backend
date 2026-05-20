import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

sourceSets {
    main {
        java.srcDir("src/main/java")
        java.srcDir("src/main/resources")
    }
    test {
        java.srcDir("src/test/java")
        java.srcDir("src/test/resources")
    }
}

group = "com.github.iamlukovkin.tradebusinessgis"
version = "2026.05"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":plot:api-adapter-spring-web"))
    implementation(project(":plot:proto"))

    implementation(project(":metric:api-adapter-spring-web"))
    implementation(project(":metric:proto"))

    implementation(project(":grpc-proto"))
    implementation(libs.grpcClient)

    implementation(libs.spring.bootstarter)
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.validation)
    implementation(libs.spring.boot.starter.security)
    implementation(libs.starterDataJpa)

    implementation(libs.jjwt.api)
    implementation(libs.jjwt.jackson)
    implementation(libs.jjwt.impl)

    implementation(libs.h2)
    implementation(libs.hibernate.core)
    implementation(libs.hibernate.spatial)
    implementation(libs.postgreSQL)

    implementation(libs.uberh3)
    implementation(libs.jtscore)

    implementation(libs.openapi)

    implementation(libs.geojsonjackson)
    implementation(libs.toolsjacksoncore)
    implementation(libs.jackson.databind)
    implementation(libs.googlegson)

    implementation(libs.mapstruct)
    annotationProcessor(libs.mapstructprocessor)
    annotationProcessor(libs.lombokmapstruct)

    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.spring.webmvctest)
    testImplementation(libs.spring.autoconfiguretest)
    testImplementation(libs.mockito.inline)
    testImplementation(libs.jackson.databind)
}

tasks.getByName<BootJar>("bootJar") {
    archiveFileName = "app.jar"
}
