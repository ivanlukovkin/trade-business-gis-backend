plugins {
    id("java-library")
}

group = "com.github.iamlukovkin.tradebusinessgis.plot.spi.spring.jpa"
version = "2026.05.17"

dependencies {
    implementation(project(":plot:spi"))
    implementation(project(":plot:shared"))
    implementation(libs.starterDataJpa)
    implementation(libs.jtscore)
}
