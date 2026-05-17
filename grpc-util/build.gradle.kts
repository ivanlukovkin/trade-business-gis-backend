plugins {
    id("java-library")
}

group = "org.lkvkn.tradegis.grpc.util"

dependencies {
    implementation(libs.io.grpc.protobuf)
}
