plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "trade-business-gis"

include(
    "api-gateway",
    "grpc-proto",
    "grpc-util",
    "user-service",
    "product-service"
)