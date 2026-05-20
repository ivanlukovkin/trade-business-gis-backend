plugins {
    `java-library`
    alias(libs.plugins.googleprotobuf)
}

dependencies {
    implementation(libs.io.grpc.stub)
    implementation(libs.io.grpc.protobuf)
    implementation(libs.io.grpc.nettyshaded)
    implementation(libs.javax.annotation.api)
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:3.25.1"
    }
    plugins {
        create("grpc") {
            artifact = "io.grpc:protoc-gen-grpc-java:${libs.versions.io.grpc.get()}"
        }
    }
    generateProtoTasks {
        all().forEach {
            it.plugins {
                create("grpc") {}
            }
        }
    }
}