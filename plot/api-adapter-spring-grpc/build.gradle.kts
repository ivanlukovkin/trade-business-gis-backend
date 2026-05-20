plugins {
    `java-library`
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

group = "com.github.iamlukovkin.tradebusinessgis.plot.api.spring.grpc"
version = "2026.05.17"

dependencies {
    implementation(libs.grpcServer)
    implementation(libs.io.grpc.protobuf)
    implementation(project(":plot:api"))
    implementation(project(":plot:proto"))
    implementation(project(":plot:shared"))
}
