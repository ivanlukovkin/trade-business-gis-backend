plugins {
    `java-library`
}

group = "com.github.iamlukovkin.tradebusinessgis.metric.spi.spring.jpa"
version = "2026.05.17"

dependencies {
    implementation(project(":metric:shared"))
    implementation(project(":metric:spi"))
    implementation(libs.starterDataJpa)
}