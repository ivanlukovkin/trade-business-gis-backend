plugins {
    `java-library`
}

dependencies {
    api(project(":product:api"))
    api(project(":product:spi"))
    api(libs.apache.commons)
}