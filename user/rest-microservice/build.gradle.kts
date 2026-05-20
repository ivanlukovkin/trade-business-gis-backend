plugins {
    application
    alias(libs.plugins.org.springframework.boot)
    alias(libs.plugins.io.spring.dependency.management)
}

dependencies {
    implementation(project(":user:api-adapter-spring-rest"))
    implementation(libs.spring.boot.starter.web)
}

application {
    mainClass = "com.github.iamlukovkin.tradebusinessgis.user.UserRestApplication"
}
