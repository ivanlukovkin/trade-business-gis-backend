plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

dependencies {
    implementation(project(":user:core"))
    implementation(project(":user:api-adapter-spring-grpc"))
    implementation(project(":user:spi-adapter-spring-jpa"))

    implementation(libs.grpcStarter)
    implementation(libs.grpcServer)
    implementation(libs.io.grpc.protobuf)
    implementation(libs.io.grpc.stub)
    implementation(libs.io.grpc.nettyshaded)
    implementation(libs.starterDataJpa)
    implementation(libs.postgreSQL)
    implementation(libs.spring.bootstarter)
}

application {
    mainClass = "com.github.iamlukovkin.tradebusinessgis.user.UserGrpcApplication"
}
