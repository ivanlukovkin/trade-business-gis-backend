plugins {
    application
}

dependencies {
    implementation(project(":grpc-proto"))
    implementation(libs.grpcServer)
    implementation(libs.jackson.databind)
    implementation(libs.grpcStarter)
    implementation(libs.starterDataJpa)
    implementation(libs.postgreSQL)
}
