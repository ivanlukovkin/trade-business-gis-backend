plugins {
    `java-library`
}

dependencies {
    api(project(":product:api"))
    api(project(":product:proto"))
    api(libs.grpcStarter)
    api(libs.grpcClient)
    api(libs.spring.boot.starter.web)
    api(libs.spring.boot.starter.validation)
    api(libs.jakarta.validation.api)
    api(libs.jackson.databind)
}
