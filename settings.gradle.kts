plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(
    "api-gateway",
    "grpc-proto",
    "grpc-util"
)

include(
    "plot",
    "plot:core",
    "plot:shared",
    "plot:spi",
    "plot:api",
    "plot:spi-adapter-spring-jpa",
    "plot:proto",
    "plot:api-adapter-spring-grpc",
    "plot:api-adapter-spring-web",
    "plot:grpc-microservice",
    "plot:rest-microservice"
)

include(
    "metric",
    "metric:core",
    "metric:shared",
    "metric:proto",
    "metric:spi",
    "metric:spi-adapter-spring-jpa",
    "metric:api",
    "metric:api-adapter-spring-web",
    "metric:api-adapter-spring-grpc",
    "metric:grpc-microservice",
)

include(
    "plot-details",
    "plot-details:api",
    "plot-details:api-adapter-spring-grpc",
    "plot-details:core",
    "plot-details:proto",
    "plot-details:shared",
    "plot-details:spi",
    "plot-details:spi-adapter-spring-jpa",
    "plot-details:grpc-microservice",
)

include(
    ":user",
    ":user:shared",
    ":user:api",
    ":user:spi",
    ":user:core",
    ":user:proto",
    ":user:api-adapter-spring-grpc",
    ":user:api-adapter-spring-rest",
    ":user:spi-adapter-spring-jpa",
    ":user:grpc-microservice",
    ":user:rest-microservice"
)

include(
    "product",
    ":product:shared",
    ":product:api",
    ":product:spi",
    ":product:core",
    ":product:proto",
    ":product:api-adapter-spring-grpc",
    ":product:api-adapter-spring-rest",
    ":product:spi-adapter-spring-jpa",
    ":product:grpc-microservice",
    ":product:rest-microservice"
)
