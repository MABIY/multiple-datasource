plugins {
    id("buildlogic.java-application-conventions")
}

group = "com.example"
version = libs.versions.project.version.get()

dependencies {
    implementation(project(":infrastructure"))
    implementation(libs.spring.boot.starter.web)
    runtimeOnly(libs.mysql.connector)
    testImplementation(libs.spring.boot.starter.test)
}

