rootProject.name = "terraverde"

pluginManagement {
    plugins {
        id("com.vaadin") version providers.gradleProperty("vaadinVersion").get()
    }
}