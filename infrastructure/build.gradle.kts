plugins {
    id("buildlogic.java-library-conventions")
}

group = "com.example"
version = libs.versions.project.version.get()

dependencies {
    api(project(":domain"))
}