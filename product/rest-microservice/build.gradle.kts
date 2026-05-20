plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

dependencies {
    implementation(project(":product:api-adapter-spring-rest"))
    implementation(libs.grpcStarter)
    implementation(libs.grpcClient)
    implementation(libs.spring.boot.starter.web)
    implementation(libs.spring.boot.starter.validation)
    implementation(libs.jackson.databind)
    implementation(libs.openapi)
}

application {
    mainClass = "com.github.iamlukovkin.tradebusinessgis.product.ProductRestApplication"
}
