plugins {
    `java-library`
    alias(libs.plugins.googleprotobuf)
}

group = "com.github.iamlukovkin.tradebusinessgis.plot"
version = "2026.05.17"

dependencies {
    implementation(libs.grpcClient)
    implementation(project(":plot:api"))
    implementation(project(":plot:proto"))
    implementation(libs.spring.boot.starter.web)
    implementation(project(":plot:shared"))
    implementation(libs.jtscore)
}
