plugins {
    `java-library`
    alias(libs.plugins.googleprotobuf)
}

group = "com.iamlukovkin.tradebusinessgis.plotdetails.api.grpc"
version = "0.0.1"

dependencies {
    implementation(libs.io.grpc.stub)
    implementation(libs.io.grpc.nettyshaded)
    implementation(libs.io.grpc.protobuf)
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:3.25.8"
    }
    plugins {
        create("grpc") {
            artifact = "io.grpc:protoc-gen-grpc-java:1.80.0"
        }
        generateProtoTasks {
            all().forEach { task ->
                task.plugins {
                    create("grpc")
                }
            }
        }
    }
}
