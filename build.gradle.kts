plugins {
    id("java")
}

group = "org.felipe"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation ("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    testImplementation ("org.junit.jupiter:junit-jupiter-api:5.10.1")
    testRuntimeOnly ("org.junit.jupiter:junit-jupiter-engine:5.10.1")
    implementation ("com.fasterxml.jackson.core:jackson-databind:2.16.1")

}

tasks.test {
    useJUnitPlatform()
}
