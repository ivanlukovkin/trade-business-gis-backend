plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

group = "com.github.iamlukovkin.tradebusinessgis.plot"
version = "2026.05.17"

dependencies {
    implementation(project(":plot:api-adapter-spring-web"))
    implementation(project(":plot:proto"))
    implementation(libs.grpcClient)
}
