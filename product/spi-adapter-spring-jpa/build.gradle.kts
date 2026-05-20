plugins {
    `java-library`
}

dependencies {
    api(project(":product:spi"))
    api(project(":product:shared"))
    api(libs.starterDataJpa)
    api(libs.postgreSQL)
    api(libs.hibernate.core)
}
