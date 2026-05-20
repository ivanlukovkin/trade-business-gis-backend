plugins { `java-library` }

group = "com.iamlukovkin.tradebusinessgis.plotdetails.core"

dependencies {
    implementation(project(":plot-details:api"))
    implementation(project(":plot-details:spi"))
    implementation(project(":plot-details:shared"))
}
