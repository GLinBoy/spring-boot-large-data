import org.gradle.api.tasks.wrapper.Wrapper

subprojects {
	tasks.register<Wrapper>("wrapper") {
		group = "Build Setup"
		description = "Generates Gradle wrapper files for this module."
	}
}
