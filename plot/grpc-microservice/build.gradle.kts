plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

group = "com.github.iamlukovkin.tradebusinessgis.plot"
version = "2026.05.17"

dependencies {
    implementation(project(":plot:core"))
    implementation(project(":plot:api-adapter-spring-grpc"))
    implementation(project(":plot:spi-adapter-spring-jpa"))
    implementation(project(":plot:spi"))
    implementation(libs.grpcServer)
    implementation(libs.postgreSQL)
    implementation(libs.hibernate.core)
    implementation(libs.hibernate.spatial)
}
