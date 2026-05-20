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

tasks.withType<ProcessResources>().configureEach {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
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

sourceSets {
    main {
        proto {
            srcDir("src/main/proto")
            srcDir("${project.rootDir}/product/proto/src/main/proto")
        }
    }
}
