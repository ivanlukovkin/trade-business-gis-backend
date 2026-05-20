plugins {
    `java-library`
}

dependencies {
    api(project(":user:spi"))
    api(project(":user:shared"))
    api(libs.starterDataJpa)
    api(libs.postgreSQL)
    api(libs.hibernate.core)
}
