plugins { `java-library` }

group = "com.iamlukovkin.tradebusinessgis.plotdetails.spi.spring.jpa"

dependencies {
    implementation(project(":plot-details:spi"))
    implementation(libs.starterDataJpa)
}
