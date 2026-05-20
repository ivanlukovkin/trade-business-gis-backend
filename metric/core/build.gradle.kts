plugins {
    `java-library`
}

group = "com.github.iamlukovkin.tradebusinessgis.metric.core"
version = "2026.05.17"

dependencies {
    implementation(project(":metric:api"))
    implementation(project(":metric:spi"))
    implementation(project(":metric:shared"))
}