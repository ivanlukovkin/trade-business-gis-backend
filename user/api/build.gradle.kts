plugins { `java-library` }

dependencies {
    api(project(":user:shared"))
    api(libs.jakarta.validation.api)
}
