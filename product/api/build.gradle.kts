plugins {
    `java-library`
}

dependencies {
    api(project(":product:shared"))
    api(libs.jakarta.validation.api)
}
