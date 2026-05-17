plugins {
    application
    alias(libs.plugins.googleprotobuf)
}

dependencies {
    implementation(project(":grpc-proto"))
    implementation(project(":grpc-util"))
    implementation(libs.starterDataJpa)
    implementation(libs.grpcServer)
    implementation(libs.grpcClient)
    implementation(libs.grpcStarter)
    implementation(libs.postgreSQL)
}
