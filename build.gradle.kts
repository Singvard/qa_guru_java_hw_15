plugins {
    java
}

repositories {
    mavenCentral()
}

dependencies {
    val assertjCoreVersion = "3.27.7"
    val datafakerVersion = "2.5.4"
    val jacksonDatabindVersion = "2.21.0"
    val junitVersion = "6.0.3"
    val jsonSchemaVersion = "6.0.0"
    val restAssuredVersion = "5.5.7"
    val typesafeConfigVersion = "1.4.3"

    testImplementation("org.assertj:assertj-core:${assertjCoreVersion}")
    testImplementation("net.datafaker:datafaker:${datafakerVersion}")
    testImplementation("com.fasterxml.jackson.core:jackson-databind:${jacksonDatabindVersion}")
    testImplementation("org.junit.jupiter:junit-jupiter:${junitVersion}")
    testImplementation("io.rest-assured:json-schema-validator:${jsonSchemaVersion}")
    testImplementation("io.rest-assured:rest-assured:${restAssuredVersion}")
    testImplementation("com.typesafe:config:${typesafeConfigVersion}")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

tasks.test {
    useJUnitPlatform()
    maxParallelForks = Runtime.getRuntime().availableProcessors()

    systemProperty("env", System.getProperty("env", "local"))

    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}