plugins {
    `java-library`
    alias(libs.plugins.googleprotobuf)
}

group = "com.github.iamlukovkin.tradebusinessgis.metric.api"
version = "2026.05.17"

dependencies {
    implementation(libs.grpcDependencies)
    implementation(libs.io.grpc.protobuf)
    implementation(libs.io.grpc.stub)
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
