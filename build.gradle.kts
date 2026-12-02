import dev.teamuts.gradle.os.OsConstants.MACOS_SILICON
import dev.teamuts.gradle.utils.pluginId
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension

plugins {
  alias(libs.plugins.spring.boot)
  alias(libs.plugins.spring.dependencyManagement)

  alias(libs.plugins.kotlin.jvm)
  alias(libs.plugins.kotlin.spring)
  alias(libs.plugins.kotlin.jpa).apply(false)
  alias(libs.plugins.kotlin.kapt).apply(false)

  alias(libs.plugins.spotless)
  alias(libs.plugins.teamuts.paymentConvention)

  alias(libs.plugins.google.osdetector) // os checker
}

val projectLibs = libs

allprojects {
  group = "dev.teamuts.vertical"
  description = "vertical-app"

  apply {
    plugin(projectLibs.plugins.spotless.pluginId())
  }

  spotless {
    kotlin {
      target("src/**/*.kt")
      targetExclude("**/generated/**", "**/build/**")

      ktfmt().googleStyle()
      trimTrailingWhitespace()
      endWithNewline()
    }

    kotlinGradle {
      target("**/*.gradle.kts")
      targetExclude("**/build/**")

      ktfmt().googleStyle()
      trimTrailingWhitespace()
      endWithNewline()
    }
  }
}

subprojects {
  apply {
    plugin(projectLibs.plugins.spring.boot.pluginId())
    plugin(projectLibs.plugins.spring.dependencyManagement.pluginId())
    plugin(projectLibs.plugins.kotlin.jvm.pluginId())
    plugin(projectLibs.plugins.kotlin.spring.pluginId())
    plugin(projectLibs.plugins.kotlin.jpa.pluginId())
    plugin(projectLibs.plugins.teamuts.paymentConvention.pluginId())
    plugin(projectLibs.plugins.google.osdetector.pluginId())
  }

  extensions.configure<KotlinJvmProjectExtension> {
    jvmToolchain(21)
    compilerOptions {
      freeCompilerArgs.add("-Xjsr305=strict")
    }
  }

  tasks.withType<Test>().configureEach {
    useJUnitPlatform()
  }

  // https://github.com/team-uts/payment-gradle-plugins
  paymentConvention {
    testLogging {
      enabled = true
    }
  }

  val mockitoAgent = configurations.maybeCreate("mockitoAgent")
  dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation(projectLibs.spring.boot.starter.webmvc)
    implementation(projectLibs.kotlin.reflect)
    implementation("tools.jackson.module:jackson-module-kotlin")
    implementation(projectLibs.kotlin.logging)

    implementation(projectLibs.teamuts.payment.shared)

    testImplementation(projectLibs.spring.boot.starter.webmvc.test)
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test")

    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    mockitoAgent(projectLibs.mockito) { isTransitive = false }

    if (osdetector.classifier == MACOS_SILICON) {
      runtimeOnly(projectLibs.netty.resolver.dns.native.macos) {
        // Only for macOS silicon chip
        artifact { classifier = MACOS_SILICON }
      }
    }
  }
}
