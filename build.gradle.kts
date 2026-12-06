plugins {
    java
    application
    alias(libs.plugins.kotlin.jvm)
}
repositories { mavenCentral() }
dependencies {
    implementation(libs.jspecify)
    implementation(libs.coroutines.core)
    implementation(libs.coroutines.jdk8)
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}
java { toolchain { languageVersion = JavaLanguageVersion.of(25) } }
kotlin {
    jvmToolchain(25)
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_25)
        freeCompilerArgs.add("-Xjspecify-annotations=strict")
    }
}
application { mainClass = "ua.kpi.comsys.java.HybridApp" }
tasks.test { useJUnitPlatform() }
