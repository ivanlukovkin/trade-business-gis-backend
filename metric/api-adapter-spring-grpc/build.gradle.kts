plugins {
    `java-library`
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

group = "com.github.iamlukovkin.tradebusinessgis.metric.api.spring.grpc"
version = "2026.05.17"

dependencies {
    implementation(libs.grpcServer)
    implementation(libs.io.grpc.protobuf)
    implementation(project(":metric:api"))
    implementation(project(":metric:proto"))
    implementation(project(":metric:shared"))
}