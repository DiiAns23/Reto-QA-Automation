plugins {
    java
    id("net.serenity-bdd.serenity-gradle-plugin") version "3.9.8"
}

group = "com.automation"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

// Versiones conservadoras probadas y estables
val serenityVersion = "3.9.8"
val cucumberVersion = "7.15.0"
val restAssuredVersion = "5.3.2"
val junitVersion = "5.10.1"
val lombokVersion = "1.18.30"

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

dependencies {
    // Serenity BDD - Core dependencies
    implementation("net.serenity-bdd:serenity-core:$serenityVersion")
    implementation("net.serenity-bdd:serenity-cucumber:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay:$serenityVersion")
    implementation("net.serenity-bdd:serenity-screenplay-rest:$serenityVersion")
    implementation("net.serenity-bdd:serenity-ensure:$serenityVersion")

    // Cucumber
    implementation("io.cucumber:cucumber-java:$cucumberVersion")
    implementation("io.cucumber:cucumber-junit-platform-engine:$cucumberVersion")
    implementation("io.cucumber:cucumber-core:$cucumberVersion")

    // RestAssured
    implementation("io.rest-assured:rest-assured:$restAssuredVersion") {
        exclude(group = "org.apache.groovy", module = "groovy")
        exclude(group = "org.apache.groovy", module = "groovy-xml")
    }
    implementation("io.rest-assured:json-path:$restAssuredVersion")
    implementation("io.rest-assured:xml-path:$restAssuredVersion")

    // JUnit 5 Platform
    testImplementation("org.junit.jupiter:junit-jupiter-api:$junitVersion")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:$junitVersion")
    testImplementation("org.junit.platform:junit-platform-suite:1.10.1")
    testImplementation("org.junit.platform:junit-platform-suite-api:1.10.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // Lombok - Para builders y getters/setters
    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")
    testCompileOnly("org.projectlombok:lombok:$lombokVersion")
    testAnnotationProcessor("org.projectlombok:lombok:$lombokVersion")

    // Jackson para serialización JSON
    implementation("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.16.1")
    implementation("com.fasterxml.jackson.core:jackson-core:2.16.1")

    // Logging
    implementation("ch.qos.logback:logback-classic:1.4.14")
    implementation("org.slf4j:slf4j-api:2.0.9")

    // Hamcrest para matchers
    testImplementation("org.hamcrest:hamcrest:2.2")
    testImplementation("org.hamcrest:hamcrest-core:2.2")

    // AssertJ (alternativa a Hamcrest)
    testImplementation("org.assertj:assertj-core:3.24.2")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.test {
    useJUnitPlatform {
        includeTags("ReqresAPI")
    }

    testLogging {
        events("passed", "skipped", "failed", "standardOut", "standardError")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showExceptions = true
        showCauses = true
        showStackTraces = true
    }

    // System properties para Cucumber
    systemProperty("cucumber.filter.tags", System.getProperty("cucumber.filter.tags") ?: "@ReqresAPI")
    systemProperty("cucumber.plugin", "json:target/cucumber-reports/cucumber.json,html:target/cucumber-reports/cucumber.html")
    systemProperty("cucumber.publish.quiet", "true")

    // Aumentar memoria si es necesario
    maxHeapSize = "1024m"

    // Continuar en caso de fallos
    ignoreFailures = false

    finalizedBy(tasks.named("aggregate"))
}

// Configuración de Serenity
serenity {
    reports = listOf("single-page-html", "json")
}

// Configuración del proyecto
tasks.register("printVersion") {
    doLast {
        println("Serenity BDD: $serenityVersion")
        println("Cucumber: $cucumberVersion")
        println("RestAssured: $restAssuredVersion")
        println("JUnit: $junitVersion")
    }
}

// Limpiar reportes anteriores antes de ejecutar
tasks.named("clean") {
    doLast {
        delete("target")
    }
}