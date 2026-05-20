plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

group = "com.github.iamlukovkin.tradebusinessgis.metric"
version = "2026.05.17"

dependencies {
    implementation(project(":metric:core"))
    implementation(project(":metric:api-adapter-spring-grpc"))
    implementation(project(":metric:spi-adapter-spring-jpa"))
    implementation(project(":metric:spi"))
    implementation(libs.grpcServer)
    implementation(libs.jackson.databind)
    implementation(libs.postgreSQL)
    implementation(libs.hibernate.core)
    implementation(libs.hibernate.spatial)
}
