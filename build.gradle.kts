plugins {
    java
    // Declare Boot & dependency-management, but DON'T apply them to the root project
    id("org.springframework.boot") version "3.3.4" apply false
    id("io.spring.dependency-management") version "1.1.7" apply false
}

group = "ca.gbc.comp3095"
version = "0.0.1-SNAPSHOT"
description = "microservice-parent"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

// ⛔ IMPORTANT: no dependencies{} block here.
// The root project is just a parent/aggregator.
// Each microservice (api-gateway, event-service, etc.) has its own
// build.gradle.kts with spring-boot-starter and spring-boot-starter-test.

tasks.withType<Test> {
    useJUnitPlatform()
}
