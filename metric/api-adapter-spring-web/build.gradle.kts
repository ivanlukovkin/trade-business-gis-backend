plugins {
    `java-library`
}

group = "com.github.iamlukovkin.tradebusinessgis.metric.spring.web"
version = "2026.05.17"

dependencies {
    implementation(libs.grpcClient)
    implementation(project(":metric:api"))
    implementation(project(":metric:proto"))
    implementation(libs.spring.boot.starter.web)
    implementation(project(":metric:shared"))
}
