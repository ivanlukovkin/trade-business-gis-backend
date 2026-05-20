plugins {
    `java-library`
}

dependencies {
    api(project(":user:api"))
    api(project(":user:proto"))
    api(libs.grpcStarter)
    api(libs.grpcServer)
}
