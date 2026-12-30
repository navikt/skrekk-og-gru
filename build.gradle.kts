plugins {
    alias(libs.plugins.kotlin.jvm)
    application
}

repositories {
    mavenCentral()
}

val ktorVersion = "3.6.3"
val prometheusVersion = "1.18.1"
val logbackVersion = "1.6.10"
val kafkaVersion = "4.4.0"
val kotlinLoggingVersion = "3.0.5"
val logstashVersion = "9.0"

dependencies {
    testImplementation("org.jetbrains.kotlin:kotlin-test")
    testImplementation(libs.junit.jupiter.engine)
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("io.ktor:ktor-server-core:${ktorVersion}")
    implementation("io.ktor:ktor-server-cio:${ktorVersion}")
    implementation("org.apache.kafka:kafka-clients:${kafkaVersion}")

    implementation("io.micrometer:micrometer-registry-prometheus:${prometheusVersion}")

    implementation("io.github.microutils:kotlin-logging-jvm:${kotlinLoggingVersion}")
    implementation("ch.qos.logback:logback-classic:${logbackVersion}")
    runtimeOnly("net.logstash.logback:logstash-logback-encoder:${logstashVersion}")
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

application {
    mainClass = "org.example.AppKt"
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}
