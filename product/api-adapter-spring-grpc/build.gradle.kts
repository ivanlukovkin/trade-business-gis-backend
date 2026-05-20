plugins {
    `java-library`
}

dependencies {
    api(project(":product:api"))
    api(project(":product:proto"))
    api(libs.grpcStarter)
    api(libs.grpcServer)
}
