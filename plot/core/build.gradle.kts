plugins {
    `java-library`
    alias(libs.plugins.googleprotobuf)
}

group = "com.github.iamlukovkin.tradebusinessgis.plot.core"
version = "2026.05.17"

dependencies {
    implementation(project(":plot:shared"))
    implementation(project(":plot:spi"))
    implementation(project(":plot:api"))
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
