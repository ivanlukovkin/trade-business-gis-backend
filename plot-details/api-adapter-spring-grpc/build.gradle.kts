plugins { `java-library` }

group = "com.iamlukovkin.tradebusinessgis.plotdetails.api.spring.grpc"

dependencies {
    implementation(project(":plot-details:proto"))
    implementation(project(":plot-details:api"))
    implementation(project(":plot-details:shared"))
    implementation(libs.grpcServer)
}
