plugins {
	kotlin("jvm") version "2.4.21"
}

group = "com.glinboy.largedata"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(26)
	}
}

repositories {
	mavenCentral()
}

val jacksonVersion = "2.23.0"

dependencies {
	implementation("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
}

kotlin {
	compilerOptions {
		freeCompilerArgs.addAll("-Xjsr305=strict")
	}
}

tasks.withType<Test> {
	useJUnitPlatform()
}
