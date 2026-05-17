plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "Trade business GIS"

include(
    "api-gateway",
    "grpc-proto",
    "grpc-util",
    "user-service",
    "product-service"
)