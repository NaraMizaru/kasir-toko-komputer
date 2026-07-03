plugins {
    id("java")
    id("application")
}

group = "com.m1zaru"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

application {
    mainClass = "com.m1zaru.kasir_toko_komputer.Main"
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

// Konfigurasi agar 'run' bisa menerima input dari stdin
tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}