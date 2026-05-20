plugins {
    `java-library`
}

dependencies {
    implementation(libs.grpcClient)
    implementation(project(":user:api"))
    implementation(project(":user:proto"))
    implementation(libs.spring.boot.starter.web)
    implementation(project(":user:shared"))
}