plugins.apply("spring-boot-web-app-plugin")
plugins.apply("spring-boot-jpa-plugin")

project.group = "ru.bogomolov.familybudget.backend.svc"
project.version = "1.0.0"

buildscript {
  dependencies {
    classpath("ru.bogomolov.build-plugins:build-plugins:1.0.0")
  }
  repositories {
    mavenLocal()
    mavenCentral()
    gradlePluginPortal()
  }
}
dependencies {
  "implementation"("ru.bogomolov.familybudget.starters:familybudget-backend-microservice-basic-starter:${project.version}")
}
tasks.getByName("pitest") {
  enabled = false
}