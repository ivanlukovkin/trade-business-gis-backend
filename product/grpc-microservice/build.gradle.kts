plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

dependencies {
    implementation(project(":product:core"))
    implementation(project(":product:api-adapter-spring-grpc"))
    implementation(project(":product:spi-adapter-spring-jpa"))

    implementation(libs.grpcStarter)
    implementation(libs.grpcServer)
    implementation(libs.starterDataJpa)
    implementation(libs.postgreSQL)
    implementation(libs.spring.bootstarter)
    implementation(libs.jackson.databind)
}

application {
    mainClass = "com.github.iamlukovkin.tradebusinessgis.product.ProductGrpcApplication"
}
