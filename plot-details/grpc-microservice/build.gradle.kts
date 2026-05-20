plugins {
    application
    alias(libs.plugins.io.spring.dependency.management)
    alias(libs.plugins.org.springframework.boot)
}

group = "com.iamlukovkin.tradebusinessgis.plotdetails"

dependencies {
    implementation(project(":plot-details:proto"))
    implementation(project(":plot-details:api"))
    implementation(project(":plot-details:api-adapter-spring-grpc"))
    implementation(project(":plot-details:core"))
    implementation(project(":plot-details:spi"))
    implementation(project(":plot-details:spi-adapter-spring-jpa"))
    implementation(libs.postgreSQL)
    implementation(libs.starterDataJpa)
    implementation(libs.grpcServer)
}
