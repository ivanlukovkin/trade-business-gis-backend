plugins {`java-library`}

dependencies {
    api(project(":user:api"))
    api(project(":user:spi"))
    api(libs.apache.commons)
}
