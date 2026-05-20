plugins {
    id("java-library")
}

group = "com.github.iamlukovkin.tradebusinessgis.plot.api"
version = "2026.05.17"

dependencies {
    implementation(project(":plot:shared"))
    api(libs.geojsonjackson)
}
