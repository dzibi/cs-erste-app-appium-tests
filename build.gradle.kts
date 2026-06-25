plugins {
    kotlin("jvm") version "1.9.24"
    id("java")
}

group = "com.steven.qa"
version = "1.0.0"

repositories {
    mavenCentral()
}

val appiumJavaClientVersion = "9.3.0"
val seleniumVersion = "4.21.0"
val junitVersion = "5.10.2"

dependencies {
    // Appium Java client (works fine from Kotlin)
    implementation("io.appium:java-client:$appiumJavaClientVersion")
    implementation("org.seleniumhq.selenium:selenium-java:$seleniumVersion")

    // JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitVersion")
    testImplementation("org.junit.jupiter:junit-jupiter-engine:$junitVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Assertions
    testImplementation("org.assertj:assertj-core:3.25.3")
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }
}
